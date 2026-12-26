package com.hospitalmithra.platform.patient;

public interface PatientRegistrationProgressPort {
    RegistrationLevel currentLevel(String patientId);
    void advance(String patientId, RegistrationLevel level, String actorSubjectId);
}
