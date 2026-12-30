package com.pragma.messaging_microservice.application.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SendSmsRequestDto {

    @Schema(description = "Recipient phone number in international format", example = "+573001112233")
    @NotBlank(message = "Phone is required")
    private String phone;

    @Schema(description = "Text of the SMS", example = "Your order is ready. Claim it with PIN 123456")
    @NotBlank(message = "Message is required")
    private String message;
}