package com.pragma.messaging_microservice.application.mapper;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;
import com.pragma.messaging_microservice.domain.model.Sms;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ISmsRequestMapperTest {

    private final ISmsRequestMapper smsRequestMapper = Mappers.getMapper(ISmsRequestMapper.class);

    @Test
    void shouldMapPhoneAndMessage() {

        SendSmsRequestDto requestDto = new SendSmsRequestDto();
        requestDto.setPhone("+573001112233");
        requestDto.setMessage("Your order is ready");

        Sms sms = smsRequestMapper.toSms(requestDto);

        assertEquals("+573001112233", sms.getPhone());
        assertEquals("Your order is ready", sms.getMessage());
    }

    @Test
    void shouldReturnNullWhenRequestIsNull() {

        assertNull(smsRequestMapper.toSms(null));
    }
}