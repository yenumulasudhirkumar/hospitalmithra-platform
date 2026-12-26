package com.hospitalmithra.platform.interoperability;

import java.util.List;

/** Coordinates consent, adapter selection, and exchange auditing. */
public class InteroperabilityGateway {
    private final List<InteroperabilityAdapter<?, ?>> adapters;
    private final ConsentPolicyPort consentPolicy;
    private final InteroperabilityAuditPort audit;

    public InteroperabilityGateway(List<InteroperabilityAdapter<?, ?>> adapters,
                                   ConsentPolicyPort consentPolicy,
                                   InteroperabilityAuditPort audit) {
        this.adapters = List.copyOf(adapters);
        this.consentPolicy = consentPolicy;
        this.audit = audit;
    }

    public InteroperabilityAdapter<?, ?> adapterFor(InteroperabilityFormat format) {
        return adapters.stream()
                .filter(adapter -> adapter.format() == format)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No adapter registered for " + format));
    }

    public void requireConsent(InteroperabilityContext context) {
        ConsentDecision decision = consentPolicy.evaluate(context);
        if (!decision.permitted()) {
            audit.recordExchange(context, "DENIED_" + decision.reasonCode(), null);
            throw new InteroperabilityDeniedException(decision.reasonCode());
        }
    }
}
