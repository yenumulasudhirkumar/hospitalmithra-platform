package com.hospitalmithra.platform.interoperability;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;

import java.util.Map;

public record InteroperabilityContext(
        AuthenticatedSubject subject,
        String organizationId,
        InteroperabilityFormat format,
        InteroperabilityOperation operation,
        String purpose,
        String consentReference,
        Map<String, String> correlationMetadata) {

    public InteroperabilityContext {
        if (organizationId == null || organizationId.isBlank()
                || format == null || operation == null
                || purpose == null || purpose.isBlank()) {
            throw new IllegalArgumentException("Interoperability context requires organization, format, operation, and purpose");
        }
        correlationMetadata = correlationMetadata == null ? Map.of() : Map.copyOf(correlationMetadata);
    }
}
