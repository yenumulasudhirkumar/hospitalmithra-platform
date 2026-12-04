package com.hospitalmithra.platform.identity;

public final class TenantContext {

    private static final ThreadLocal<String> ORGANIZATION_ID = new ThreadLocal<>();

    private TenantContext() {
    }

    public static void setOrganizationId(String organizationId) {
        ORGANIZATION_ID.set(organizationId);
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
    }
}
