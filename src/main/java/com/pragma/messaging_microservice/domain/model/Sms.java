package com.pragma.messaging_microservice.domain.model;

public class Sms {

    private String phone;
    private String message;

    public Sms() {
        // Explicit no-arg constructor required for object instantiation and mapper bindings
    }

    public Sms(String phone, String message) {
        this.phone = phone;
        this.message = message;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}