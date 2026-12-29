package com.hospitalmithra.platform.abha;
public interface AbhaLinkPort {
    void link(String organizationId, String patientId, String addressCiphertext, String addressFingerprint, String reference);
}
