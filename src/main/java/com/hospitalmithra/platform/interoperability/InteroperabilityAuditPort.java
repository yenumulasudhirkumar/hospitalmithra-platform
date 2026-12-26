package com.hospitalmithra.platform.interoperability;

public interface InteroperabilityAuditPort {
    void recordExchange(InteroperabilityContext context, String outcome, String externalReference);
}
