package com.pragma.messaging_microservice.application.mapper;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;
import com.pragma.messaging_microservice.domain.model.Sms;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface ISmsRequestMapper {

    Sms toSms(SendSmsRequestDto sendSmsRequestDto);
}