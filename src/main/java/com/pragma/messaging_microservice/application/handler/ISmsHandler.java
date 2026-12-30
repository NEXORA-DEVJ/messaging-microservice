package com.pragma.messaging_microservice.application.handler;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;

public interface ISmsHandler {

    void sendSms(SendSmsRequestDto sendSmsRequestDto);
}