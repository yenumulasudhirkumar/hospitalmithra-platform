package com.hospitalmithra.platform.audit;

import java.time.Instant;
import java.util.Map;

public record AuditEvent(
        String organizationId,
        String actorSubjectId,
        String action,
        String resourceType,
        String resourceId,
        String correlationId,
        AuditOutcome outcome,
        Instant occurredAt,
        Map<String, String> metadata) {

    public AuditEvent {
        if (action == null || action.isBlank() || resourceType == null || resourceType.isBlank()
                || outcome == null || occurredAt == null) {
            throw new IllegalArgumentException("Audit event requires action, resource type, outcome, and timestamp");
        }
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}
