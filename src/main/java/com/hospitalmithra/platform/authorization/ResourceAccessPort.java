package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;

public interface ResourceAccessPort {
    boolean canAccess(AuthenticatedSubject subject, AuthorizationContext context);
}
