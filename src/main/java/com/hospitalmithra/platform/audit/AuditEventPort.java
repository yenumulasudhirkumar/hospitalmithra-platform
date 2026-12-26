package com.hospitalmithra.platform.audit;

public interface AuditEventPort {
    void append(AuditEvent event);
}
