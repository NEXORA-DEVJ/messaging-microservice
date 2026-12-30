package com.pragma.messaging_microservice.domain.exception;

public class ExternalServiceException extends DomainException {

    public ExternalServiceException(String message) {
        super(message);
    }
}