package com.hospitalmithra.platform.patient;

import java.util.List;

public interface PatientDuplicateCheckPort {
    List<PatientMatchCandidate> findCandidates(PatientRegistrationRequest request);
}
