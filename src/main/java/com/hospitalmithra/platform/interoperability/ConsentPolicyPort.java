package com.hospitalmithra.platform.interoperability;

public interface ConsentPolicyPort {
    ConsentDecision evaluate(InteroperabilityContext context);
}
