package com.hospitalmithra.platform.abha;
public record AbhaVerificationResult(Status status, String reference, String message) {
    public enum Status { VERIFIED, REFUSED, DEFERRED, INVALID, EXPIRED }
}
