package com.hospitalmithra.platform.authorization.policy;

import com.hospitalmithra.platform.authorization.AuthorizationContext;
import com.hospitalmithra.platform.authorization.AuthorizationPolicy;
import com.hospitalmithra.platform.authorization.PermissionGrantPort;
import com.hospitalmithra.platform.authorization.PolicyDecision;

public class PermissionPolicy implements AuthorizationPolicy {
    private final PermissionGrantPort grants;

    public PermissionPolicy(PermissionGrantPort grants) { this.grants = grants; }
    @Override
    public String name() { return "permission-grant"; }

    @Override
    public PolicyDecision evaluate(AuthorizationContext context) {
        return grants.hasPermission(context.subject(), context.organizationId(), context.branchId(), context.action())
                ? PolicyDecision.allow(name())
                : PolicyDecision.deny(name(), "permission_denied");
    }
}
