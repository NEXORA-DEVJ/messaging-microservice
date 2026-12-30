package com.pragma.messaging_microservice.domain.usecase;

import com.pragma.messaging_microservice.domain.api.ISmsServicePort;
import com.pragma.messaging_microservice.domain.exception.InvalidSmsDataException;
import com.pragma.messaging_microservice.domain.model.Sms;
import com.pragma.messaging_microservice.domain.spi.ISmsSenderPort;
import com.pragma.messaging_microservice.domain.util.DomainConstants;
import com.pragma.messaging_microservice.domain.util.DomainMessages;
import com.pragma.messaging_microservice.domain.util.FieldName;

public class SmsUseCase implements ISmsServicePort {

    private final ISmsSenderPort smsSenderPort;

    public SmsUseCase(ISmsSenderPort smsSenderPort) {
        this.smsSenderPort = smsSenderPort;
    }

    @Override
    public void sendSms(Sms sms) {

        if (sms == null) {

            throw new InvalidSmsDataException(DomainMessages.SMS_DATA_NULL);
        }

        validatePhone(sms.getPhone());
        validateMessage(sms.getMessage());

        smsSenderPort.send(sms);
    }

    private void validatePhone(String phone) {

        if (isBlank(phone)) {

            throw new InvalidSmsDataException(DomainMessages.requiredField(FieldName.PHONE));
        }

        if (phone.length() > DomainConstants.MAX_PHONE_LENGTH || !phone.matches(DomainConstants.PHONE_REGEX)) {

            throw new InvalidSmsDataException(DomainMessages.invalidPhone(DomainConstants.MAX_PHONE_LENGTH));
        }
    }

    private void validateMessage(String message) {

        if (isBlank(message)) {

            throw new InvalidSmsDataException(DomainMessages.requiredField(FieldName.MESSAGE));
        }

        if (message.length() > DomainConstants.MAX_SMS_LENGTH) {

            throw new InvalidSmsDataException(
                    DomainMessages.maxLengthExceeded(FieldName.MESSAGE, DomainConstants.MAX_SMS_LENGTH));
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}