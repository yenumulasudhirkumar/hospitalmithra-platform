package com.hospitalmithra.platform.membership;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "hospitalmithra.bootstrap.admin.enabled", havingValue = "true")
public class MembershipBootstrapRunner implements ApplicationRunner {
    private final MembershipManagementPort memberships;
    private final String organizationId;
    private final MembershipAssignmentRequest request;

    public MembershipBootstrapRunner(MembershipManagementPort memberships,
            @Value("${hospitalmithra.bootstrap.admin.organization-id:}") String organizationId,
            @Value("${hospitalmithra.bootstrap.admin.issuer:}") String issuer,
            @Value("${hospitalmithra.bootstrap.admin.subject-id:}") String subjectId,
            @Value("${hospitalmithra.bootstrap.admin.verified-email:}") String verifiedEmail) {
        this.memberships = memberships;
        this.organizationId = organizationId;
        this.request = new MembershipAssignmentRequest(issuer, subjectId, verifiedEmail, "HOSPITAL_ADMIN", null);
    }

    @Override
    public void run(ApplicationArguments args) {
        if (organizationId.isBlank()) throw new IllegalStateException("Bootstrap organization id is required");
        memberships.assign(organizationId, request);
    }
}
