package com.hospitalmithra.platform.patient;

import java.util.List;

public interface PatientLinkagePort {
    List<PatientMatchCandidate> findCandidates(PatientIdentity source);
    void recordLinkageDecision(PatientIdentity source, PatientMatchCandidate candidate,
                               PatientLinkageDecision decision, String reviewerSubjectId);
}
