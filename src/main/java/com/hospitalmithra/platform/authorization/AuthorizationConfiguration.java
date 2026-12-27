package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.audit.AuthorizationAuditAdapter;
import com.hospitalmithra.platform.authorization.policy.ActiveMembershipPolicy;
import com.hospitalmithra.platform.authorization.policy.AuthenticatedSubjectPolicy;
import com.hospitalmithra.platform.authorization.policy.BranchAccessPolicy;
import com.hospitalmithra.platform.authorization.policy.PermissionPolicy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AuthorizationConfiguration {
    @Bean
    AuthorizationPolicyPipeline authorizationPolicyPipeline(
            ActiveMembershipPort activeMembershipPort,
            BranchAccessPort branchAccessPort,
            PermissionGrantPort permissionGrantPort,
            AuthorizationAuditAdapter authorizationAuditAdapter) {
        return new AuthorizationPolicyPipeline(List.of(
                new AuthenticatedSubjectPolicy(),
                new ActiveMembershipPolicy(activeMembershipPort),
                new BranchAccessPolicy(branchAccessPort),
                new PermissionPolicy(permissionGrantPort)), authorizationAuditAdapter);
    }

    @Bean
    AuthorizationService authorizationService(AuthorizationPolicyPipeline pipeline) {
        return new AuthorizationService(pipeline);
    }
}
