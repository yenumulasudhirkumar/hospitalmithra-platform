package com.hospitalmithra.platform.authorization;

public record PolicyDecision(PolicyResult result, String policy, String reasonCode) {
    public static PolicyDecision allow(String policy) { return new PolicyDecision(PolicyResult.ALLOW, policy, "allowed"); }
    public static PolicyDecision deny(String policy, String reasonCode) { return new PolicyDecision(PolicyResult.DENY, policy, reasonCode); }
    public static PolicyDecision notApplicable(String policy) { return new PolicyDecision(PolicyResult.NOT_APPLICABLE, policy, "not_applicable"); }
}
