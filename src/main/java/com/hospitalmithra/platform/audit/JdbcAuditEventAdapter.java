package com.hospitalmithra.platform.audit;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.Timestamp;
import java.util.UUID;

/** Persists the sanitized audit contract without exposing audit storage to domain code. */
public class JdbcAuditEventAdapter implements AuditEventPort {
    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public JdbcAuditEventAdapter(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void append(AuditEvent event) {
        final String metadataJson;
        try {
            metadataJson = objectMapper.writeValueAsString(event.metadata());
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Audit metadata could not be serialized", exception);
        }

        jdbcTemplate.update("""
                INSERT INTO audit_events
                    (id, organization_id, actor_subject_id, action, resource_type,
                     resource_id, correlation_id, outcome, occurred_at, metadata_json)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """,
                UUID.randomUUID().toString(),
                event.organizationId(),
                event.actorSubjectId(),
                event.action(),
                event.resourceType(),
                event.resourceId(),
                event.correlationId(),
                event.outcome().name(),
                Timestamp.from(event.occurredAt()),
                metadataJson);
    }
}
