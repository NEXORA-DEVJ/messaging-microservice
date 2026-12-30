package com.pragma.messaging_microservice.infrastructure.output.aws.adapter;

import com.pragma.messaging_microservice.domain.exception.ExternalServiceException;
import com.pragma.messaging_microservice.domain.model.Sms;
import com.pragma.messaging_microservice.domain.spi.ISmsSenderPort;
import com.pragma.messaging_microservice.domain.util.DomainMessages;
import com.pragma.messaging_microservice.infrastructure.configuration.SmsProviderProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.MessageAttributeValue;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(
        name = SmsProviderProperties.PROVIDER_PROPERTY,
        havingValue = SmsProviderProperties.AWS,
        matchIfMissing = true
)
public class AwsSnsSmsAdapter implements ISmsSenderPort {

    private static final String SMS_TYPE_ATTRIBUTE = "AWS.SNS.SMS.SMSType";
    private static final String TRANSACTIONAL_SMS = "Transactional";
    private static final String STRING_DATA_TYPE = "String";

    private static final String SMS_SENT_LOG_MESSAGE = "SMS accepted by AWS with message id {}";
    private static final String SMS_FAILED_LOG_MESSAGE = "AWS rejected the SMS";

    private final SnsClient snsClient;

    @Override
    public void send(Sms sms) {

        try {

            PublishResponse response = snsClient.publish(buildRequest(sms));

            log.info(SMS_SENT_LOG_MESSAGE, response.messageId());

        } catch (SdkException exception) {

            log.error(SMS_FAILED_LOG_MESSAGE, exception);
            throw new ExternalServiceException(DomainMessages.SMS_DELIVERY_FAILED);
        }
    }

    private PublishRequest buildRequest(Sms sms) {

        MessageAttributeValue transactionalType = MessageAttributeValue.builder()
                .dataType(STRING_DATA_TYPE)
                .stringValue(TRANSACTIONAL_SMS)
                .build();

        return PublishRequest.builder()
                .phoneNumber(sms.getPhone())
                .message(sms.getMessage())
                .messageAttributes(Map.of(SMS_TYPE_ATTRIBUTE, transactionalType))
                .build();
    }
}