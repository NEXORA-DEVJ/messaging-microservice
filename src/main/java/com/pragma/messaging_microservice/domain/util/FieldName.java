package com.pragma.messaging_microservice.domain.util;

public enum FieldName {

    PHONE("Phone"),
    MESSAGE("Message");

    private final String label;

    FieldName(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}