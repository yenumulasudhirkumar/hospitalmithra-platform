package com.hospitalmithra.platform.patient;

public record RegistrationRequirement(
        CareContext careContext,
        RegistrationLevel requiredLevel,
        String requirementCode,
        boolean mandatory) {

    public RegistrationRequirement {
        if (careContext == null || requiredLevel == null
                || requirementCode == null || requirementCode.isBlank()) {
            throw new IllegalArgumentException("Registration requirement is incomplete");
        }
    }
}
