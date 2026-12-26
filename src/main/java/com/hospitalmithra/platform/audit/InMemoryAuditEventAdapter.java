package com.hospitalmithra.platform.audit;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Test/development adapter. Production will use an append-only JPA adapter. */
public class InMemoryAuditEventAdapter implements AuditEventPort {
    private final List<AuditEvent> events = new CopyOnWriteArrayList<>();

    @Override
    public void append(AuditEvent event) { events.add(event); }

    public List<AuditEvent> events() { return List.copyOf(events); }
}
