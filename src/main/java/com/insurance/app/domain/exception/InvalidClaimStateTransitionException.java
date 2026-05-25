package com.insurance.app.domain.exception;

public class InvalidClaimStateTransitionException extends DomainException {
    public InvalidClaimStateTransitionException(String message) {
        super(message);
    }
}
