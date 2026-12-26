package com.hospitalmithra.platform.security.crypto;

import java.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/** Development/staging adapter; production should use a KMS/HSM implementation. */
public final class ConfiguredKeyManagementAdapter implements KeyManagementPort {
    private final String keyId;
    private final SecretKey key;

    public ConfiguredKeyManagementAdapter(String keyId, String base64Key) {
        if (keyId == null || keyId.isBlank() || base64Key == null || base64Key.isBlank()) {
            throw new IllegalArgumentException("Encryption key id and key material are required");
        }
        final byte[] decoded;
        try {
            decoded = Base64.getDecoder().decode(base64Key);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Encryption key must be valid base64", e);
        }
        if (decoded.length != 32) {
            throw new IllegalArgumentException("AES-256 encryption key must contain exactly 32 bytes");
        }
        this.keyId = keyId;
        this.key = new SecretKeySpec(decoded, "AES");
    }

    @Override public String currentKeyId() { return keyId; }
    @Override public SecretKey currentKey() { return key; }

    @Override
    public SecretKey keyFor(String requestedKeyId) {
        if (!keyId.equals(requestedKeyId)) {
            throw new CryptoOperationException("Encryption key is not available: " + requestedKeyId);
        }
        return key;
    }
}
