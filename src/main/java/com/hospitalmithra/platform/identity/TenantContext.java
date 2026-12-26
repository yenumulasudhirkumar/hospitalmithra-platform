package com.hospitalmithra.platform.identity;

public final class TenantContext {

    private static final ThreadLocal<String> ORGANIZATION_ID = new ThreadLocal<>();
    private static final ThreadLocal<AuthenticatedSubject> AUTHENTICATED_SUBJECT = new ThreadLocal<>();

    private TenantContext() {
    }

    public static void setOrganizationId(String organizationId) {
        ORGANIZATION_ID.set(organizationId);
    }

    public static void setSubject(AuthenticatedSubject subject) {
        AUTHENTICATED_SUBJECT.set(subject);
    }

    public static String requireSubjectId() {
        AuthenticatedSubject subject = AUTHENTICATED_SUBJECT.get();
        if (subject == null) {
            throw new IllegalStateException("No authenticated subject is associated with the request");
        }
        return subject.subjectId();
    }

    public static AuthenticatedSubject requireSubject() {
        AuthenticatedSubject subject = AUTHENTICATED_SUBJECT.get();
        if (subject == null) {
            throw new IllegalStateException("No authenticated subject is associated with the request");
        }
        return subject;
    }

    public static String requireOrganizationId() {
        String organizationId = ORGANIZATION_ID.get();
        if (organizationId == null || organizationId.isBlank()) {
            throw new IllegalStateException("No organization is associated with the authenticated request");
        }
        return organizationId;
    }

    public static void clear() {
        ORGANIZATION_ID.remove();
        AUTHENTICATED_SUBJECT.remove();
    }
}
