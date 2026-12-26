package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;

public record AuthorizationContext(AuthenticatedSubject subject, String organizationId, String branchId,
                                   String resourceType, String resourceId, String action) {
    public AuthorizationContext {
        if (subject == null || organizationId == null || organizationId.isBlank()
                || action == null || action.isBlank()) {
            throw new IllegalArgumentException("Authorization context requires subject, organization, and action");
        }
    }
}
