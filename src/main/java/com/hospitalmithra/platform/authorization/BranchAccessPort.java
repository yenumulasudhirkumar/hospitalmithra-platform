package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;

public interface BranchAccessPort {
    boolean canAccessBranch(AuthenticatedSubject subject, String organizationId, String branchId);
}
