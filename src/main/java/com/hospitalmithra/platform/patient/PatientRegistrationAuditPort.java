package com.hospitalmithra.platform.patient;

public interface PatientRegistrationAuditPort {
    void record(RegistrationChannel channel, String organizationId, String branchId,
                String actorSubjectId, String action, String patientId, String outcome);
}
