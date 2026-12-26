package com.hospitalmithra.platform.authorization.policy;

import com.hospitalmithra.platform.authorization.ActiveMembershipPort;
import com.hospitalmithra.platform.authorization.AuthorizationContext;
import com.hospitalmithra.platform.authorization.AuthorizationPolicy;
import com.hospitalmithra.platform.authorization.PolicyDecision;

public class ActiveMembershipPolicy implements AuthorizationPolicy {
    private final ActiveMembershipPort memberships;

    public ActiveMembershipPolicy(ActiveMembershipPort memberships) { this.memberships = memberships; }
    @Override
    public String name() { return "active-membership"; }

    @Override
    public PolicyDecision evaluate(AuthorizationContext context) {
        return memberships.hasActiveMembership(context.subject(), context.organizationId())
                ? PolicyDecision.allow(name())
                : PolicyDecision.deny(name(), "inactive_or_missing_membership");
    }
}
