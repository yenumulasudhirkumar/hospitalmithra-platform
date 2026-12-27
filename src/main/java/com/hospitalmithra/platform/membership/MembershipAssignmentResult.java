package com.hospitalmithra.platform.membership;
public record MembershipAssignmentResult(String membershipId, String userId, String organizationId,
        String roleCode, String branchId, String status) {}
