package com.insurance.app.domain.exception;

public class PolicyNotActiveException extends DomainException {
    public PolicyNotActiveException(String message) {
        super(message);
    }
}
