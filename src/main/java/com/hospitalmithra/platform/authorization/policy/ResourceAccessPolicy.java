package com.hospitalmithra.platform.authorization.policy;

import com.hospitalmithra.platform.authorization.AuthorizationContext;
import com.hospitalmithra.platform.authorization.AuthorizationPolicy;
import com.hospitalmithra.platform.authorization.PolicyDecision;
import com.hospitalmithra.platform.authorization.ResourceAccessPort;

public class ResourceAccessPolicy implements AuthorizationPolicy {
    private final ResourceAccessPort resourceAccess;

    public ResourceAccessPolicy(ResourceAccessPort resourceAccess) { this.resourceAccess = resourceAccess; }
    @Override
    public String name() { return "resource-access"; }

    @Override
    public PolicyDecision evaluate(AuthorizationContext context) {
        if (context.resourceType() == null || context.resourceType().isBlank()
                || context.resourceId() == null || context.resourceId().isBlank()) {
            return PolicyDecision.notApplicable(name());
        }
        return resourceAccess.canAccess(context.subject(), context)
                ? PolicyDecision.allow(name())
                : PolicyDecision.deny(name(), "resource_access_denied");
    }
}
