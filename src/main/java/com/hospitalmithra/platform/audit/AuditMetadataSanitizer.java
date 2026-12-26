package com.hospitalmithra.platform.audit;

import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public final class AuditMetadataSanitizer {
    private static final Set<String> BLOCKED_KEYS = Set.of(
            "password", "secret", "token", "authorization", "cookie", "client_secret",
            "abha_number", "abha_address", "patient_name", "patient_phone", "patient_email",
            "clinical_note", "medical_history", "health_record", "request_body", "response_body");

    private AuditMetadataSanitizer() { }

    public static Map<String, String> sanitize(Map<String, String> metadata) {
        if (metadata == null || metadata.isEmpty()) {
            return Map.of();
        }
        return metadata.entrySet().stream()
                .filter(entry -> entry.getKey() != null
                        && !BLOCKED_KEYS.contains(entry.getKey().toLowerCase(Locale.ROOT)))
                .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
