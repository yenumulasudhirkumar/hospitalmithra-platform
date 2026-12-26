package com.hospitalmithra.platform.audit;

import java.time.Clock;
import java.time.Instant;
import java.util.Map;

public class AuditService {
    private final AuditEventPort eventPort;
    private final Clock clock;

    public AuditService(AuditEventPort eventPort) {
        this(eventPort, Clock.systemUTC());
    }

    public AuditService(AuditEventPort eventPort, Clock clock) {
        this.eventPort = eventPort;
        this.clock = clock;
    }

    public void record(String organizationId, String actorSubjectId, String action,
                       String resourceType, String resourceId, String correlationId,
                       AuditOutcome outcome, Map<String, String> metadata) {
        eventPort.append(new AuditEvent(
                organizationId,
                actorSubjectId,
                action,
                resourceType,
                resourceId,
                correlationId,
                outcome,
                Instant.now(clock),
                AuditMetadataSanitizer.sanitize(metadata)));
    }
}
