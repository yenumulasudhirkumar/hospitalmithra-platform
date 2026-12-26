package com.hospitalmithra.platform.security.crypto;

import javax.crypto.SecretKey;

/** Boundary for KMS/HSM-backed key retrieval. Implementations must not log key material. */
public interface KeyManagementPort {
    String currentKeyId();
    SecretKey currentKey();
    SecretKey keyFor(String keyId);
}
