package com.hospitalmithra.platform.identity;

/** Provider-neutral identity established after OIDC token validation. */
public record AuthenticatedSubject(String issuer, String subjectId, String verifiedEmail) {

    public AuthenticatedSubject {
        if (issuer == null || issuer.isBlank()
                || subjectId == null || subjectId.isBlank()
                || verifiedEmail == null || verifiedEmail.isBlank()) {
            throw new IllegalArgumentException("Authenticated subject requires issuer, subject, and verified email");
        }
    }
}
