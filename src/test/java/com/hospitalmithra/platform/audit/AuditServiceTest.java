package com.hospitalmithra.platform.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AuditServiceTest {
    @Test
    void recordsSanitizedEventWithUtcTimestamp() {
        InMemoryAuditEventAdapter adapter = new InMemoryAuditEventAdapter();
        AuditService service = new AuditService(
                adapter, Clock.fixed(Instant.parse("2026-12-27T00:00:00Z"), ZoneOffset.UTC));

        service.record("org-1", "subject-1", "attendance:check_in", "attendance", "att-1",
                "corr-1", AuditOutcome.SUCCESS,
                Map.of("branch_id", "branch-1", "abha_number", "must-not-be-stored"));

        AuditEvent event = adapter.events().getFirst();
        assertEquals(Instant.parse("2026-12-27T00:00:00Z"), event.occurredAt());
        assertEquals("branch-1", event.metadata().get("branch_id"));
        assertFalse(event.metadata().containsKey("abha_number"));
    }
}
