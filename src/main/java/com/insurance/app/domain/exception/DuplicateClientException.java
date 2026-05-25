package com.insurance.app.domain.exception;

public class DuplicateClientException extends DomainException {
    public DuplicateClientException(String message) {
        super(message);
    }
}
