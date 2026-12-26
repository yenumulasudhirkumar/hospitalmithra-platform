package com.hospitalmithra.platform.patient;

public interface PatientRegistryPort {
    PatientRegistrationResult createActive(PatientRegistrationRequest request, String actorSubjectId);
    PatientRegistrationResult createPending(PatientRegistrationRequest request);
    PatientRegistrationResult verifyPending(String patientId, String actorSubjectId);
}
