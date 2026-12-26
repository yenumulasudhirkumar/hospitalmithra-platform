package com.hospitalmithra.platform.security.crypto;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/** Versioned envelope format: HM1:key-id:nonce:ciphertext, all binary parts base64 encoded. */
public final class AesGcmFieldEncryptor implements FieldEncryptor {
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";
    private static final int NONCE_BYTES = 12;
    private static final int TAG_BITS = 128;
    private static final String FORMAT = "HM1";

    private final KeyManagementPort keys;
    private final SecureRandom random;

    public AesGcmFieldEncryptor(KeyManagementPort keys) {
        this(keys, new SecureRandom());
    }

    AesGcmFieldEncryptor(KeyManagementPort keys, SecureRandom random) {
        this.keys = keys;
        this.random = random;
    }

    @Override
    public String encrypt(String plaintext) {
        if (plaintext == null) {
            throw new IllegalArgumentException("Plaintext must not be null");
        }
        try {
            byte[] nonce = new byte[NONCE_BYTES];
            random.nextBytes(nonce);
            String keyId = keys.currentKeyId();
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, keys.currentKey(), new GCMParameterSpec(TAG_BITS, nonce));
            byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
            return FORMAT + ":" + keyId + ":" + encode(nonce) + ":" + encode(ciphertext);
        } catch (GeneralSecurityException e) {
            throw new CryptoOperationException("Unable to encrypt sensitive value", e);
        }
    }

    @Override
    public String decrypt(String encodedCiphertext) {
        String[] parts = encodedCiphertext == null ? new String[0] : encodedCiphertext.split(":", -1);
        if (parts.length != 4 || !FORMAT.equals(parts[0]) || parts[1].isBlank()) {
            throw new CryptoOperationException("Invalid encrypted value format");
        }
        try {
            byte[] nonce = Base64.getUrlDecoder().decode(parts[2]);
            byte[] ciphertext = Base64.getUrlDecoder().decode(parts[3]);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, keys.keyFor(parts[1]), new GCMParameterSpec(TAG_BITS, nonce));
            return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new CryptoOperationException("Unable to decrypt sensitive value", e);
        }
    }

    private static String encode(byte[] value) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(value);
    }
}
