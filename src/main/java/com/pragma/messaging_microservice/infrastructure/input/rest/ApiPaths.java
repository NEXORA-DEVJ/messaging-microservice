package com.pragma.messaging_microservice.infrastructure.input.rest;

public final class ApiPaths {

    public static final String MESSAGES = "/api/v1/messages";
    public static final String SMS_SEGMENT = "/sms";
    public static final String SMS = MESSAGES + SMS_SEGMENT;

    private ApiPaths() {
        throw new IllegalStateException("Utility class");
    }
}