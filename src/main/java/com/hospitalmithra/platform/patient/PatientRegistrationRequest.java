package com.hospitalmithra.platform.patient;

import java.time.LocalDate;

public record PatientRegistrationRequest(
        String organizationId,
        String branchId,
        String patientName,
        LocalDate dateOfBirth,
        String phone,
        String emergencyContact,
        String registrantName,
        String registrantRelationship,
        boolean registrationConsent,
        RegistrationChannel channel) {

    public PatientRegistrationRequest {
        if (organizationId == null || organizationId.isBlank()
                || branchId == null || branchId.isBlank()
                || patientName == null || patientName.isBlank()
                || channel == null) {
            throw new IllegalArgumentException("Organization, branch, patient name, and channel are required");
        }
    }
}
