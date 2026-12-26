package com.hospitalmithra.platform.authorization;

public interface AuthorizationPolicy {
    String name();
    PolicyDecision evaluate(AuthorizationContext context);
}
