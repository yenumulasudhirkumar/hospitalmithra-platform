package com.hospitalmithra.platform.authorization.policy;

import com.hospitalmithra.platform.authorization.AuthorizationContext;
import com.hospitalmithra.platform.authorization.AuthorizationPolicy;
import com.hospitalmithra.platform.authorization.PolicyDecision;

public class AuthenticatedSubjectPolicy implements AuthorizationPolicy {
    @Override
    public String name() { return "authenticated-subject"; }

    @Override
    public PolicyDecision evaluate(AuthorizationContext context) {
        return context.subject() == null
                ? PolicyDecision.deny(name(), "missing_authenticated_subject")
                : PolicyDecision.allow(name());
    }
}
