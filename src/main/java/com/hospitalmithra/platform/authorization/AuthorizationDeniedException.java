package com.hospitalmithra.platform.authorization;

public class AuthorizationDeniedException extends RuntimeException {
    public AuthorizationDeniedException(String reasonCode) {
        super("Authorization denied: " + reasonCode);
    }
}
