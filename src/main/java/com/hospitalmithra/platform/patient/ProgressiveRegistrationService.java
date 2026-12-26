package com.hospitalmithra.platform.patient;

import java.util.Comparator;

public class ProgressiveRegistrationService {
    private final RegistrationPolicyPort policyPort;
    private final PatientRegistrationProgressPort progressPort;
    private final RegistrationProgressAuditPort auditPort;

    public ProgressiveRegistrationService(RegistrationPolicyPort policyPort,
                                          PatientRegistrationProgressPort progressPort,
                                          RegistrationProgressAuditPort auditPort) {
        this.policyPort = policyPort;
        this.progressPort = progressPort;
        this.auditPort = auditPort;
    }

    public RegistrationLevel requiredLevel(String organizationId, String branchId, CareContext careContext) {
        return policyPort.requirementsFor(organizationId, branchId, careContext).stream()
                .filter(RegistrationRequirement::mandatory)
                .map(RegistrationRequirement::requiredLevel)
                .max(Comparator.comparingInt(Enum::ordinal))
                .orElse(RegistrationLevel.BASIC);
    }

    public void advance(String patientId, String organizationId, String branchId,
                        CareContext careContext, RegistrationLevel target, String actorSubjectId) {
        RegistrationLevel required = requiredLevel(organizationId, branchId, careContext);
        if (target.ordinal() < required.ordinal()) {
            throw new IllegalArgumentException("Registration level does not satisfy the care-context policy");
        }
        RegistrationLevel current = progressPort.currentLevel(patientId);
        if (target.ordinal() < current.ordinal()) {
            throw new IllegalArgumentException("Registration level cannot move backwards");
        }
        progressPort.advance(patientId, target, actorSubjectId);
        auditPort.record(patientId, organizationId, branchId, careContext, current, target, actorSubjectId);
    }
}
