package com.pragma.messaging_microservice.infrastructure.configuration;

import com.pragma.messaging_microservice.domain.api.ISmsServicePort;
import com.pragma.messaging_microservice.domain.spi.ISmsSenderPort;
import com.pragma.messaging_microservice.domain.usecase.SmsUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public ISmsServicePort smsServicePort(ISmsSenderPort smsSenderPort) {

        return new SmsUseCase(smsSenderPort);
    }
}