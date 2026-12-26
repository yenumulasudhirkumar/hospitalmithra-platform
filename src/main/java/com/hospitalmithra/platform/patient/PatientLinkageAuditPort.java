package com.hospitalmithra.platform.patient;

public interface PatientLinkageAuditPort {
    void record(PatientIdentity source, PatientMatchCandidate candidate,
                PatientLinkageDecision decision, String actorSubjectId);
}
