package com.pragma.messaging_microservice.infrastructure.configuration;

public final class SmsProviderProperties {

    public static final String PROVIDER_PROPERTY = "messaging.sms.provider";
    public static final String AWS = "aws";
    public static final String CONSOLE = "console";

    private SmsProviderProperties() {
        throw new IllegalStateException("Utility class");
    }
}