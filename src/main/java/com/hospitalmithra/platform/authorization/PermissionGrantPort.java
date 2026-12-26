package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;

public interface PermissionGrantPort {
    boolean hasPermission(AuthenticatedSubject subject, String organizationId, String branchId, String action);
}
