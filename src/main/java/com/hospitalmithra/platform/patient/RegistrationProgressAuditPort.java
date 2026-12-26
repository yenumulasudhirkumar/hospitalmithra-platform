package com.hospitalmithra.platform.patient;

public interface RegistrationProgressAuditPort {
    void record(String patientId, String organizationId, String branchId,
                CareContext careContext, RegistrationLevel from, RegistrationLevel to,
                String actorSubjectId);
}
