package com.hospitalmithra.platform.interoperability;

public class InteroperabilityDeniedException extends RuntimeException {
    public InteroperabilityDeniedException(String reasonCode) {
        super("Interoperability exchange denied: " + reasonCode);
    }
}
