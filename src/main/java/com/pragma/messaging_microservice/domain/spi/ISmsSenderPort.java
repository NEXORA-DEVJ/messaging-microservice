package com.pragma.messaging_microservice.domain.spi;

import com.pragma.messaging_microservice.domain.model.Sms;

public interface ISmsSenderPort {

    void send(Sms sms);
}