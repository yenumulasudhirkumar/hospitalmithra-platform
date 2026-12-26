package com.hospitalmithra.platform.patient;

import java.util.List;

/** Finds candidates; it never silently merges patient records. */
public class PatientRecordLinkageService {
    private final PatientLinkagePort linkagePort;
    private final PatientLinkageAuditPort auditPort;

    public PatientRecordLinkageService(PatientLinkagePort linkagePort, PatientLinkageAuditPort auditPort) {
        this.linkagePort = linkagePort;
        this.auditPort = auditPort;
    }

    public List<PatientMatchCandidate> findCandidates(PatientIdentity source) {
        return linkagePort.findCandidates(source);
    }

    public void decide(PatientIdentity source, PatientMatchCandidate candidate,
                       PatientLinkageDecision decision, String reviewerSubjectId) {
        if (decision == PatientLinkageDecision.LINK && candidate.requiresHumanReview()
                && (reviewerSubjectId == null || reviewerSubjectId.isBlank())) {
            throw new IllegalArgumentException("A reviewed patient link requires an authorized reviewer");
        }
        linkagePort.recordLinkageDecision(source, candidate, decision, reviewerSubjectId);
        auditPort.record(source, candidate, decision, reviewerSubjectId);
    }
}
