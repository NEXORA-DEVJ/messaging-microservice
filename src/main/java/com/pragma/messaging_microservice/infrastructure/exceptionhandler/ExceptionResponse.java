package com.pragma.messaging_microservice.infrastructure.exceptionhandler;

import java.time.LocalDateTime;

public record ExceptionResponse(String message, int statusCode, LocalDateTime timestamp) {
}