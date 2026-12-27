package com.hospitalmithra.platform.membership;

import com.hospitalmithra.platform.audit.*;
import com.hospitalmithra.platform.authorization.*;
import com.hospitalmithra.platform.identity.TenantContext;
import com.hospitalmithra.platform.shared.web.PlatformRequestContextHolder;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/v1/organizations/{organizationId}/memberships")
public class MembershipController {
    private final AuthorizationService authorization; private final MembershipManagementPort memberships; private final AuditService audit;
    public MembershipController(AuthorizationService authorization, MembershipManagementPort memberships, AuditService audit) {
        this.authorization = authorization; this.memberships = memberships; this.audit = audit;
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    MembershipAssignmentResult assign(@PathVariable String organizationId, @Valid @RequestBody MembershipAssignmentRequest request) {
        var subject = TenantContext.requireSubject();
        authorization.require(new AuthorizationContext(subject, organizationId, request.branchId(), "membership", null, "organization:manage_members"));
        MembershipAssignmentResult result = memberships.assign(organizationId, request);
        audit.record(organizationId, subject.subjectId(), "membership.assign", "membership", result.membershipId(),
                PlatformRequestContextHolder.currentCorrelationId(), AuditOutcome.SUCCESS,
                Map.of("role_code", request.roleCode(), "branch_id", request.branchId() == null ? "" : request.branchId()));
        return result;
    }
}
