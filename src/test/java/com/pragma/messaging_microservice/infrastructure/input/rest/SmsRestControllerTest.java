package com.pragma.messaging_microservice.infrastructure.input.rest;

import com.pragma.messaging_microservice.application.dto.request.SendSmsRequestDto;
import com.pragma.messaging_microservice.application.handler.ISmsHandler;
import com.pragma.messaging_microservice.domain.exception.ExternalServiceException;
import com.pragma.messaging_microservice.domain.exception.InvalidSmsDataException;
import com.pragma.messaging_microservice.infrastructure.exceptionhandler.ControllerAdvisor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class SmsRestControllerTest {

    private static final String SMS_URL = "/api/v1/messages/sms";

    @Mock
    private ISmsHandler smsHandler;

    @InjectMocks
    private SmsRestController smsRestController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private SendSmsRequestDto requestDto;

    @BeforeEach
    void setUp() {

        mockMvc = MockMvcBuilders.standaloneSetup(smsRestController)
                .setControllerAdvice(new ControllerAdvisor())
                .build();
        objectMapper = new ObjectMapper();

        requestDto = new SendSmsRequestDto();
        requestDto.setPhone("+573001112233");
        requestDto.setMessage("Your order is ready. Claim it with PIN 123456");
    }

    @Test
    void shouldReturnNoContentWhenSmsIsSent() throws Exception {

        mockMvc.perform(post(SMS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNoContent());

        verify(smsHandler, times(1)).sendSms(any(SendSmsRequestDto.class));
    }

    @Test
    void shouldReturnBadRequestWhenPhoneIsMissing() throws Exception {

        requestDto.setPhone(null);

        mockMvc.perform(post(SMS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("phone: Phone is required"));

        verifyNoInteractions(smsHandler);
    }

    @Test
    void shouldReturnBadRequestWhenDomainRejectsTheSms() throws Exception {

        doThrow(new InvalidSmsDataException("Message must have at most 160 characters"))
                .when(smsHandler).sendSms(any(SendSmsRequestDto.class));

        mockMvc.perform(post(SMS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Message must have at most 160 characters"));
    }

    @Test
    void shouldReturnServiceUnavailableWhenProviderFails() throws Exception {

        doThrow(new ExternalServiceException("The SMS could not be delivered, please try again later"))
                .when(smsHandler).sendSms(any(SendSmsRequestDto.class));

        mockMvc.perform(post(SMS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.message").value("The SMS could not be delivered, please try again later"));
    }
}