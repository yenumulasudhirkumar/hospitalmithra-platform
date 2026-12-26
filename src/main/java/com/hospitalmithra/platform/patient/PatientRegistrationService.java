package com.hospitalmithra.platform.patient;

import java.util.List;

/** Coordinates reception and QR registration without coupling to persistence or transport. */
public class PatientRegistrationService {
    private final PatientRegistryPort registry;
    private final PatientDuplicateCheckPort duplicateChecker;
    private final PatientRegistrationAuditPort audit;

    public PatientRegistrationService(PatientRegistryPort registry,
                                      PatientDuplicateCheckPort duplicateChecker,
                                      PatientRegistrationAuditPort audit) {
        this.registry = registry;
        this.duplicateChecker = duplicateChecker;
        this.audit = audit;
    }

    public PatientRegistrationResult register(PatientRegistrationRequest request, String actorSubjectId) {
        requireConsent(request);
        List<PatientMatchCandidate> candidates = duplicateChecker.findCandidates(request);
        if (!candidates.isEmpty()) {
            PatientRegistrationResult pending = request.channel() == RegistrationChannel.QR_SELF_SERVICE
                    ? registry.createPending(request)
                    : new PatientRegistrationResult(null, PatientRegistrationStatus.PENDING_VERIFICATION,
                    true, "Possible existing patient found; staff verification is required");
            audit.record(request.channel(), request.organizationId(), request.branchId(), actorSubjectId,
                    "patient_registration", pending.patientId(), "DUPLICATE_REVIEW_REQUIRED");
            return new PatientRegistrationResult(pending.patientId(), pending.status(), true,
                    "Possible existing patient found; staff verification is required");
        }
        PatientRegistrationResult result = request.channel() == RegistrationChannel.RECEPTION
                ? registry.createActive(request, actorSubjectId)
                : registry.createPending(request);
        audit.record(request.channel(), request.organizationId(), request.branchId(), actorSubjectId,
                "patient_registration", result.patientId(), result.status().name());
        return result;
    }

    public PatientRegistrationResult verifyPending(String patientId, String organizationId,
                                                   String branchId, String actorSubjectId) {
        PatientRegistrationResult result = registry.verifyPending(patientId, actorSubjectId);
        audit.record(RegistrationChannel.RECEPTION, organizationId, branchId, actorSubjectId,
                "patient_registration_verify", patientId, result.status().name());
        return result;
    }

    private static void requireConsent(PatientRegistrationRequest request) {
        if (!request.registrationConsent()) {
            throw new IllegalArgumentException("Registration consent is required");
        }
    }
}
