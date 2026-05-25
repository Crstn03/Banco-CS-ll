package com.insurance.app.domain.exception;

public class ClaimAlreadyProcessedException extends DomainException {
    public ClaimAlreadyProcessedException(String message) {
        super(message);
    }
}
