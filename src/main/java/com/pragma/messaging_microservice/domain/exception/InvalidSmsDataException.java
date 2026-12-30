package com.pragma.messaging_microservice.domain.exception;

public class InvalidSmsDataException extends InvalidDataException {

    public InvalidSmsDataException(String message) {
        super(message);
    }
}