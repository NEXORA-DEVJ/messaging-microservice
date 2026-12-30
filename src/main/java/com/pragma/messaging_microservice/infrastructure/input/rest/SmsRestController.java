package com.pragma.messaging_microservice.infrastructure.input.rest;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;
import com.pragma.messaging_microservice.application.handler.ISmsHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiPaths.MESSAGES)
@RequiredArgsConstructor
@Tag(name = "Messages", description = "Endpoints for sending notifications")
public class SmsRestController {

    private final ISmsHandler smsHandler;

    @Operation(summary = "Send an SMS to a phone number")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "SMS accepted by the provider"),
            @ApiResponse(responseCode = "400", description = "Invalid phone or message"),
            @ApiResponse(responseCode = "503", description = "The SMS provider is not available")
    })
    @PostMapping(ApiPaths.SMS_SEGMENT)
    public ResponseEntity<Void> sendSms(@Valid @RequestBody SendSmsRequestDto sendSmsRequestDto) {

        smsHandler.sendSms(sendSmsRequestDto);

        return ResponseEntity.noContent().build();
    }
}