package com.pragma.messaging_microservice.infrastructure.configuration;

import com.pragma.messaging_microservice.domain.model.RoleName;
import com.pragma.messaging_microservice.infrastructure.security.SecurityConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import javax.crypto.SecretKey;
import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityConfigurationTest {

    private static final String SMS_URL = "/api/v1/messages/sms";
    private static final String SMS_BODY = "{\"phone\":\"+573001112233\",\"message\":\"Your order is ready\"}";
    private static final Long USER_ID = 1L;
    private static final long ONE_HOUR_SECONDS = 3600L;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SecretKey jwtSigningKey;

    @Test
    void shouldReturnUnauthorizedWhenSendingSmsWithoutToken() throws Exception {

        mockMvc.perform(post(SMS_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SMS_BODY))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value(SecurityConstants.AUTHENTICATION_REQUIRED_MESSAGE));
    }

    @Test
    void shouldReturnForbiddenWhenClientTriesToSendSms() throws Exception {

        mockMvc.perform(post(SMS_URL)
                        .header(HttpHeaders.AUTHORIZATION, bearerTokenFor(RoleName.CLIENT))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SMS_BODY))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").value(SecurityConstants.ACCESS_DENIED_MESSAGE));
    }

    @Test
    void shouldLetEmployeeSendSmsWithConsoleProvider() throws Exception {

        mockMvc.perform(post(SMS_URL)
                        .header(HttpHeaders.AUTHORIZATION, bearerTokenFor(RoleName.EMPLOYEE))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(SMS_BODY))
                .andExpect(status().isNoContent());
    }

    private String bearerTokenFor(RoleName roleName) {

        String token = Jwts.builder()
                .subject(String.valueOf(USER_ID))
                .claim(SecurityConstants.ROLE_CLAIM, roleName.name())
                .claim(Claims.EXPIRATION, Instant.now().plusSeconds(ONE_HOUR_SECONDS).getEpochSecond())
                .signWith(jwtSigningKey)
                .compact();
        return SecurityConstants.BEARER_PREFIX + token;
    }
}