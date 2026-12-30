package com.pragma.messaging_microservice.infrastructure.configuration;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;

@Configuration
@EnableConfigurationProperties(AwsProperties.class)
@ConditionalOnProperty(
        name = SmsProviderProperties.PROVIDER_PROPERTY,
        havingValue = SmsProviderProperties.AWS,
        matchIfMissing = true
)
public class AwsSnsConfiguration {

    @Bean
    public SnsClient snsClient(AwsProperties awsProperties) {

        return SnsClient.builder()
                .region(Region.of(awsProperties.region()))
                .build();
    }
}