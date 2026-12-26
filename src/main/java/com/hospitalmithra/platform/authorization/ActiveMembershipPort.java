package com.hospitalmithra.platform.authorization;

import com.hospitalmithra.platform.identity.AuthenticatedSubject;

public interface ActiveMembershipPort {
    boolean hasActiveMembership(AuthenticatedSubject subject, String organizationId);
}
