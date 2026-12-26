package com.hospitalmithra.platform.interoperability;

public record ConsentDecision(boolean permitted, String reasonCode) {
    public static ConsentDecision permitted(String reasonCode) { return new ConsentDecision(true, reasonCode); }
    public static ConsentDecision denied(String reasonCode) { return new ConsentDecision(false, reasonCode); }
}
