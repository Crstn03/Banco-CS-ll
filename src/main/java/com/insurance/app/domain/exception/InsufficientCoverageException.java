package com.insurance.app.domain.exception;

public class InsufficientCoverageException extends DomainException {
    public InsufficientCoverageException(String message) {
        super(message);
    }
}
