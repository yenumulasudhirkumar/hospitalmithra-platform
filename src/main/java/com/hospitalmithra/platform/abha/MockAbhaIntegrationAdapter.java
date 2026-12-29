package com.hospitalmithra.platform.abha;
import java.util.UUID;
/** Local-only adapter. Replace this adapter with the official ABDM sandbox adapter later. */
public class MockAbhaIntegrationAdapter implements AbhaIntegrationPort {
    @Override public AbhaVerificationResult verify(AbhaVerificationRequest request) {
        if (request.consent() == AbhaConsentDecision.REFUSED) return new AbhaVerificationResult(AbhaVerificationResult.Status.REFUSED, null, "Patient refused ABHA processing");
        if (request.consent() == AbhaConsentDecision.DEFERRED) return new AbhaVerificationResult(AbhaVerificationResult.Status.DEFERRED, null, "Patient deferred ABHA processing");
        if ("000000".equals(request.otp())) return new AbhaVerificationResult(AbhaVerificationResult.Status.EXPIRED, null, "Verification session expired");
        if (!"123456".equals(request.otp())) return new AbhaVerificationResult(AbhaVerificationResult.Status.INVALID, null, "Invalid verification code");
        return new AbhaVerificationResult(AbhaVerificationResult.Status.VERIFIED, UUID.randomUUID().toString(), "ABHA verified in mock adapter");
    }
}
