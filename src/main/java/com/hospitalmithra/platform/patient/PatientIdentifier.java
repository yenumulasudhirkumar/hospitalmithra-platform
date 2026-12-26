package com.hospitalmithra.platform.patient;

public record PatientIdentifier(
        PatientIdentifierType type,
        String valueReference,
        String assigningOrganizationId,
        boolean verified) {

    public PatientIdentifier {
        if (type == null || valueReference == null || valueReference.isBlank()) {
            throw new IllegalArgumentException("Patient identifier requires a type and value reference");
        }
    }
}
