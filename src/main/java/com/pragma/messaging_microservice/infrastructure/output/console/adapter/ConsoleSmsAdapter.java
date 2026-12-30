package com.pragma.messaging_microservice.infrastructure.output.console.adapter;

import com.pragma.messaging_microservice.domain.model.Sms;
import com.pragma.messaging_microservice.domain.spi.ISmsSenderPort;
import com.pragma.messaging_microservice.infrastructure.configuration.SmsProviderProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@ConditionalOnProperty(name = SmsProviderProperties.PROVIDER_PROPERTY, havingValue = SmsProviderProperties.CONSOLE)
public class ConsoleSmsAdapter implements ISmsSenderPort {

    private static final String SIMULATED_SMS_LOG_MESSAGE = "Simulated SMS to {}: {}";

    @Override
    public void send(Sms sms) {

        log.info(SIMULATED_SMS_LOG_MESSAGE, sms.getPhone(), sms.getMessage());
    }
}