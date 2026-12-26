package com.hospitalmithra.platform.audit;

import com.hospitalmithra.platform.authorization.AuthorizationAuditPort;
import com.hospitalmithra.platform.authorization.AuthorizationContext;
import com.hospitalmithra.platform.authorization.PolicyDecision;

import java.util.Map;

public class AuthorizationAuditAdapter implements AuthorizationAuditPort {
    private final AuditService auditService;

    public AuthorizationAuditAdapter(AuditService auditService) {
        this.auditService = auditService;
    }

    @Override
    public void record(AuthorizationContext context, PolicyDecision decision) {
        auditService.record(
                context.organizationId(),
                context.subject().subjectId(),
                context.action(),
                context.resourceType() == null ? "authorization" : context.resourceType(),
                context.resourceId(),
                null,
                decision.result().name().equals("ALLOW") ? AuditOutcome.SUCCESS : AuditOutcome.DENIED,
                Map.of("policy", decision.policy(), "reason_code", decision.reasonCode()));
    }
}
