package com.hospitalmithra.platform.patient;

import java.util.Set;

/** Internal identity. External identifiers are references and never replace this ID. */
public record PatientIdentity(
        String patientId,
        String organizationId,
        PatientIdentityStatus status,
        Set<PatientIdentifier> identifiers) {

    public PatientIdentity {
        if (patientId == null || patientId.isBlank() || organizationId == null || organizationId.isBlank()
                || status == null) {
            throw new IllegalArgumentException("Patient identity requires id, organization, and status");
        }
        identifiers = identifiers == null ? Set.of() : Set.copyOf(identifiers);
    }
}
