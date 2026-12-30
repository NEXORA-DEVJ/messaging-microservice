package com.pragma.messaging_microservice.application.handler.impl;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;
import com.pragma.messaging_microservice.application.handler.ISmsHandler;
import com.pragma.messaging_microservice.application.mapper.ISmsRequestMapper;
import com.pragma.messaging_microservice.domain.api.ISmsServicePort;
import com.pragma.messaging_microservice.domain.model.Sms;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsHandler implements ISmsHandler {

    private final ISmsServicePort smsServicePort;
    private final ISmsRequestMapper smsRequestMapper;

    @Override
    public void sendSms(SendSmsRequestDto sendSmsRequestDto) {

        Sms sms = smsRequestMapper.toSms(sendSmsRequestDto);

        smsServicePort.sendSms(sms);
    }
}