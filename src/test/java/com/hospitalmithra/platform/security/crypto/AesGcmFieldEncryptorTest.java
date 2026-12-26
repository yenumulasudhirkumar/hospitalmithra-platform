package com.hospitalmithra.platform.security.crypto;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HexFormat;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;

class AesGcmFieldEncryptorTest {
    private static final SecretKeySpec KEY = new SecretKeySpec(
            HexFormat.of().parseHex("00112233445566778899aabbccddeeff"), "AES");

    private final KeyManagementPort keyManagement = new KeyManagementPort() {
        @Override public String currentKeyId() { return "test-key-1"; }
        @Override public SecretKey currentKey() { return KEY; }
        @Override public SecretKey keyFor(String keyId) { return KEY; }
    };

    @Test
    void encryptsAndDecryptsWithoutStoringPlaintext() {
        AesGcmFieldEncryptor encryptor = new AesGcmFieldEncryptor(keyManagement);
        String encrypted = encryptor.encrypt("ABHA-EXAMPLE");

        assertNotEquals("ABHA-EXAMPLE", encrypted);
        assertEquals("ABHA-EXAMPLE", encryptor.decrypt(encrypted));
    }

    @Test
    void usesRandomNonce() {
        AesGcmFieldEncryptor encryptor = new AesGcmFieldEncryptor(keyManagement);
        assertNotEquals(encryptor.encrypt("same"), encryptor.encrypt("same"));
    }

    @Test
    void rejectsTamperedCiphertext() {
        AesGcmFieldEncryptor encryptor = new AesGcmFieldEncryptor(keyManagement);
        String encrypted = encryptor.encrypt("sensitive");
        int separator = encrypted.lastIndexOf(':');
        char replacement = encrypted.charAt(separator + 1) == 'A' ? 'B' : 'A';
        String tampered = encrypted.substring(0, separator + 1) + replacement
                + encrypted.substring(separator + 2);

        assertThrows(CryptoOperationException.class, () -> encryptor.decrypt(tampered));
    }
}
