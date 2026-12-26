package com.hospitalmithra.platform.security.crypto;

public interface FieldEncryptor {
    String encrypt(String plaintext);
    String decrypt(String encodedCiphertext);
}
