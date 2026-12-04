package com.hospitalmithra.platform.shared.web;

import java.time.Instant;

/** Stable error envelope for API clients and support diagnostics. */
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        String correlationId) {
}
