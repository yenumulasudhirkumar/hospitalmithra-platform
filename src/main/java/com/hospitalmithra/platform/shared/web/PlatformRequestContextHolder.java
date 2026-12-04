package com.hospitalmithra.platform.shared.web;

/** Holds request metadata that must be available to logs and cross-cutting services. */
public final class PlatformRequestContextHolder {

    private static final ThreadLocal<String> CORRELATION_ID = new ThreadLocal<>();

    private PlatformRequestContextHolder() {
    }

    public static void setCorrelationId(String correlationId) {
        CORRELATION_ID.set(correlationId);
    }

    public static String currentCorrelationId() {
        String correlationId = CORRELATION_ID.get();
        return correlationId == null ? "unknown" : correlationId;
    }

    public static void clear() {
        CORRELATION_ID.remove();
    }
}
