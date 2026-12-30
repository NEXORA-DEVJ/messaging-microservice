package com.pragma.messaging_microservice.domain.usecase;

import com.pragma.messaging_microservice.domain.exception.InvalidSmsDataException;
import com.pragma.messaging_microservice.domain.model.Sms;
import com.pragma.messaging_microservice.domain.spi.ISmsSenderPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class SmsUseCaseTest {

    private static final String PHONE = "+573001112233";
    private static final String MESSAGE = "Your order is ready. Claim it with PIN 123456";
    private static final int MAX_SMS_LENGTH = 160;

    @Mock
    private ISmsSenderPort smsSenderPort;

    @InjectMocks
    private SmsUseCase smsUseCase;

    @Test
    void shouldSendSmsWhenPhoneAndMessageAreValid() {

        Sms sms = new Sms(PHONE, MESSAGE);

        smsUseCase.sendSms(sms);

        verify(smsSenderPort, times(1)).send(sms);
    }

    @Test
    void shouldAcceptPhoneWithoutPlusSign() {

        Sms sms = new Sms("3001112233", MESSAGE);

        smsUseCase.sendSms(sms);

        verify(smsSenderPort, times(1)).send(sms);
    }

    @Test
    void shouldRejectNullSms() {

        assertRejected(null, "Sms data must not be null");
    }

    @Test
    void shouldRejectBlankPhone() {

        assertRejected(new Sms(" ", MESSAGE), "Phone is required");
    }

    @Test
    void shouldRejectPhoneWithLetters() {

        assertRejected(new Sms("+57300ABC2233", MESSAGE),
                "Phone must have at most 13 characters, digits only and optional leading '+'");
    }

    @Test
    void shouldRejectPhoneLongerThanThirteenCharacters() {

        assertRejected(new Sms("+5730011122334", MESSAGE),
                "Phone must have at most 13 characters, digits only and optional leading '+'");
    }

    @Test
    void shouldRejectBlankMessage() {

        assertRejected(new Sms(PHONE, null), "Message is required");
    }

    @Test
    void shouldRejectMessageLongerThanOneSms() {

        assertRejected(new Sms(PHONE, "a".repeat(MAX_SMS_LENGTH + 1)), "Message must have at most 160 characters");
    }

    private void assertRejected(Sms sms, String expectedMessage) {

        InvalidSmsDataException exception = assertThrows(
                InvalidSmsDataException.class,
                () -> smsUseCase.sendSms(sms)
        );

        assertEquals(expectedMessage, exception.getMessage());
        verifyNoInteractions(smsSenderPort);
    }
}