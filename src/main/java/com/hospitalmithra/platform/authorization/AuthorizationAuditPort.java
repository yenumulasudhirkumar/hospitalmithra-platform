package com.hospitalmithra.platform.authorization;

public interface AuthorizationAuditPort {
    void record(AuthorizationContext context, PolicyDecision decision);
    AuthorizationAuditPort NO_OP = (context, decision) -> { };
}
