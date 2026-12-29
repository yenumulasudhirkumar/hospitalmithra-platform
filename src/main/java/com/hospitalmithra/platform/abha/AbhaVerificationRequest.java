package com.hospitalmithra.platform.abha;
import jakarta.validation.constraints.NotBlank;
public record AbhaVerificationRequest(@NotBlank String patientId, @NotBlank String abhaAddress,
        String otp, AbhaConsentDecision consent) {
    public AbhaVerificationRequest { if (consent == null) consent = AbhaConsentDecision.DEFERRED; }
}
