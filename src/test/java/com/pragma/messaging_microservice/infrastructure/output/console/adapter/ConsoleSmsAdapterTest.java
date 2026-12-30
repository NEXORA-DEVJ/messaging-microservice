package com.pragma.messaging_microservice.infrastructure.output.console.adapter;

import com.pragma.messaging_microservice.domain.model.Sms;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class ConsoleSmsAdapterTest {

    private final ConsoleSmsAdapter consoleSmsAdapter = new ConsoleSmsAdapter();

    @Test
    void shouldLogTheSmsWithoutCallingAnyProvider() {

        Sms sms = new Sms("+573001112233", "Your order is ready");

        assertDoesNotThrow(() -> consoleSmsAdapter.send(sms));
    }
}