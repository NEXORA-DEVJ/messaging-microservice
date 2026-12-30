package com.pragma.messaging_microservice.application.handler.impl;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;
import com.pragma.messaging_microservice.application.mapper.ISmsRequestMapper;
import com.pragma.messaging_microservice.domain.api.ISmsServicePort;
import com.pragma.messaging_microservice.domain.model.Sms;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SmsHandlerTest {

    @Mock
    private ISmsServicePort smsServicePort;

    @Mock
    private ISmsRequestMapper smsRequestMapper;

    @InjectMocks
    private SmsHandler smsHandler;

    @Test
    void shouldMapRequestAndDelegateToServicePort() {

        SendSmsRequestDto requestDto = new SendSmsRequestDto();
        Sms sms = new Sms();
        when(smsRequestMapper.toSms(requestDto)).thenReturn(sms);

        smsHandler.sendSms(requestDto);

        verify(smsServicePort, times(1)).sendSms(sms);
    }
}