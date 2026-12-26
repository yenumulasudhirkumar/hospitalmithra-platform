package com.hospitalmithra.platform.authorization.policy;

import com.hospitalmithra.platform.authorization.AuthorizationContext;
import com.hospitalmithra.platform.authorization.AuthorizationPolicy;
import com.hospitalmithra.platform.authorization.BranchAccessPort;
import com.hospitalmithra.platform.authorization.PolicyDecision;

public class BranchAccessPolicy implements AuthorizationPolicy {
    private final BranchAccessPort branchAccess;

    public BranchAccessPolicy(BranchAccessPort branchAccess) { this.branchAccess = branchAccess; }
    @Override
    public String name() { return "branch-access"; }

    @Override
    public PolicyDecision evaluate(AuthorizationContext context) {
        if (context.branchId() == null || context.branchId().isBlank()) {
            return PolicyDecision.notApplicable(name());
        }
        return branchAccess.canAccessBranch(context.subject(), context.organizationId(), context.branchId())
                ? PolicyDecision.allow(name())
                : PolicyDecision.deny(name(), "branch_access_denied");
    }
}
