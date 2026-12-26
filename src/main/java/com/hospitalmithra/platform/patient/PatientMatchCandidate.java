package com.hospitalmithra.platform.patient;

import java.util.Set;

public record PatientMatchCandidate(
        String sourcePatientId,
        String candidatePatientId,
        PatientMatchReason reason,
        int confidenceScore,
        Set<String> matchedSignals,
        boolean requiresHumanReview) {

    public PatientMatchCandidate {
        if (sourcePatientId == null || candidatePatientId == null || reason == null
                || confidenceScore < 0 || confidenceScore > 100) {
            throw new IllegalArgumentException("Invalid patient match candidate");
        }
        matchedSignals = matchedSignals == null ? Set.of() : Set.copyOf(matchedSignals);
    }
}
