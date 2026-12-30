package com.pragma.messaging_microservice.domain.util;

public final class DomainConstants {

    public static final int MAX_PHONE_LENGTH = 13;
    public static final String PHONE_REGEX = "^\\+?[0-9]+$";
    public static final int MAX_SMS_LENGTH = 160;
    public static final String TIME_ZONE_ID = "America/Bogota";

    private DomainConstants() {
        throw new IllegalStateException("Utility class");
    }
}