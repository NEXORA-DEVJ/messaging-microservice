package com.pragma.messaging_microservice.domain.api;

import com.pragma.messaging_microservice.domain.model.Sms;

public interface ISmsServicePort {

    void sendSms(Sms sms);
}