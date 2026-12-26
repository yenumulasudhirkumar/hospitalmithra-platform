package com.hospitalmithra.platform.patient;

public record PatientRegistrationResult(
        String patientId,
        PatientRegistrationStatus status,
        boolean duplicateReviewRequired,
        String message) {
}
