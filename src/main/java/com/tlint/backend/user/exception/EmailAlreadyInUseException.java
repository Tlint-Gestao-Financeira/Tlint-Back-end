package com.tlint.backend.user.exception;

public class EmailAlreadyInUseException extends RuntimeException {
    
    public EmailAlreadyInUseException() {
        super("Email already in use");
    }
}
