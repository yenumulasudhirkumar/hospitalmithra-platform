package com.hospitalmithra.platform.authorization;

import java.util.List;

public class AuthorizationPolicyPipeline {
    private final List<AuthorizationPolicy> policies;
    private final AuthorizationAuditPort auditPort;

    public AuthorizationPolicyPipeline(List<AuthorizationPolicy> policies, AuthorizationAuditPort auditPort) {
        this.policies = List.copyOf(policies);
        this.auditPort = auditPort == null ? AuthorizationAuditPort.NO_OP : auditPort;
    }

    public PolicyDecision evaluate(AuthorizationContext context) {
        boolean policyApplied = false;
        for (AuthorizationPolicy policy : policies) {
            PolicyDecision decision = policy.evaluate(context);
            if (decision.result() == PolicyResult.DENY) {
                auditPort.record(context, decision);
                return decision;
            }
            if (decision.result() == PolicyResult.ALLOW) {
                policyApplied = true;
            }
        }
        if (!policyApplied) {
            PolicyDecision decision = PolicyDecision.deny("authorization-policy-pipeline", "no_applicable_policy");
            auditPort.record(context, decision);
            return decision;
        }
        PolicyDecision decision = PolicyDecision.allow("authorization-policy-pipeline");
        auditPort.record(context, decision);
        return decision;
    }

    public void require(AuthorizationContext context) {
        PolicyDecision decision = evaluate(context);
        if (decision.result() != PolicyResult.ALLOW) {
            throw new AuthorizationDeniedException(decision.reasonCode());
        }
    }
}
