package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.authorization.policy.AuthenticatedSubjectPolicy;
import com.hospitalmithra.platform.authorization.policy.PermissionPolicy;
import com.hospitalmithra.platform.identity.AuthenticatedSubject;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AuthorizationPolicyPipelineTest {
    private static final AuthenticatedSubject SUBJECT = new AuthenticatedSubject(
            "https://issuer.example", "subject-1", "admin@example.com");

    @Test
    void deniesWhenPermissionIsMissing() {
        PermissionGrantPort grants = (subject, organizationId, branchId, action) -> false;
        AuthorizationPolicyPipeline pipeline = new AuthorizationPolicyPipeline(List.of(
                new AuthenticatedSubjectPolicy(), new PermissionPolicy(grants)), null);
        PolicyDecision decision = pipeline.evaluate(new AuthorizationContext(
                SUBJECT, "org-1", null, "membership", null, "organization:manage_members"));
        assertEquals(PolicyResult.DENY, decision.result());
        assertEquals("permission_denied", decision.reasonCode());
    }

    @Test
    void allowsAuthenticatedSubjectWithPermission() {
        PermissionGrantPort grants = (subject, organizationId, branchId, action) -> true;
        AuthorizationPolicyPipeline pipeline = new AuthorizationPolicyPipeline(List.of(
                new AuthenticatedSubjectPolicy(), new PermissionPolicy(grants)), null);
        PolicyDecision decision = pipeline.evaluate(new AuthorizationContext(
                SUBJECT, "org-1", null, "membership", null, "organization:manage_members"));
        assertEquals(PolicyResult.ALLOW, decision.result());
    }
}
