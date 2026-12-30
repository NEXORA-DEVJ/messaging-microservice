package com.pragma.messaging_microservice.domain.util;

public final class DomainMessages {

    public static final String SMS_DATA_NULL = "Sms data must not be null";
    public static final String SMS_DELIVERY_FAILED = "The SMS could not be delivered, please try again later";

    private static final String REQUIRED_FIELD = "%s is required";
    private static final String MAX_LENGTH_EXCEEDED = "%s must have at most %d characters";
    private static final String INVALID_PHONE = "%s must have at most %d characters, digits only and optional leading '+'";

    private DomainMessages() {
        throw new IllegalStateException("Utility class");
    }

    public static String requiredField(FieldName field) {
        return String.format(REQUIRED_FIELD, field.getLabel());
    }

    public static String maxLengthExceeded(FieldName field, int maxLength) {
        return String.format(MAX_LENGTH_EXCEEDED, field.getLabel(), maxLength);
    }

    public static String invalidPhone(int maxLength) {
        return String.format(INVALID_PHONE, FieldName.PHONE.getLabel(), maxLength);
    }
}