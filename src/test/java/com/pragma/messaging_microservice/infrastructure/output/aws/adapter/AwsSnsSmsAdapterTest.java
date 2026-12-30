package com.pragma.messaging_microservice.infrastructure.output.aws.adapter;

import com.pragma.messaging_microservice.domain.exception.ExternalServiceException;
import com.pragma.messaging_microservice.domain.model.Sms;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;
import software.amazon.awssdk.services.sns.model.SnsException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AwsSnsSmsAdapterTest {

    private static final String CLIENT_PHONE = "+573001112233";
    private static final String TEXT = "Your order is ready. Claim it with PIN 123456";
    private static final String SMS_TYPE_ATTRIBUTE = "AWS.SNS.SMS.SMSType";
    private static final String DELIVERY_FAILED = "The SMS could not be delivered, please try again later";

    @Mock
    private SnsClient snsClient;

    @InjectMocks
    private AwsSnsSmsAdapter awsSnsSmsAdapter;

    @Captor
    private ArgumentCaptor<PublishRequest> requestCaptor;

    @Test
    void shouldPublishTransactionalSmsToClientPhone() {

        when(snsClient.publish(any(PublishRequest.class)))
                .thenReturn(PublishResponse.builder().messageId("message-id").build());

        awsSnsSmsAdapter.send(new Sms(CLIENT_PHONE, TEXT));

        verify(snsClient).publish(requestCaptor.capture());
        PublishRequest request = requestCaptor.getValue();
        assertEquals(CLIENT_PHONE, request.phoneNumber());
        assertEquals(TEXT, request.message());
        assertEquals("Transactional", request.messageAttributes().get(SMS_TYPE_ATTRIBUTE).stringValue());
    }

    @Test
    void shouldTranslateAwsRejectionIntoExternalServiceException() {

        when(snsClient.publish(any(PublishRequest.class)))
                .thenThrow(SnsException.builder().message("Unverified number").build());

        assertDeliveryFails();
    }

    @Test
    void shouldTranslateMissingCredentialsIntoExternalServiceException() {

        when(snsClient.publish(any(PublishRequest.class)))
                .thenThrow(SdkClientException.create("Unable to load credentials"));

        assertDeliveryFails();
    }

    private void assertDeliveryFails() {

        Sms sms = new Sms(CLIENT_PHONE, TEXT);

        ExternalServiceException exception = assertThrows(
                ExternalServiceException.class,
                () -> awsSnsSmsAdapter.send(sms)
        );

        assertEquals(DELIVERY_FAILED, exception.getMessage());
    }
}