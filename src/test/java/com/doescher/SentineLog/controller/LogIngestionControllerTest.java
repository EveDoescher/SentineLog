package com.doescher.SentineLog.controller;

import com.doescher.SentineLog.dto.LogDto;
import com.doescher.SentineLog.service.RabbitMQService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = LogIngestionController.class)
class LogIngestionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private RabbitMQService rabbitMQService;

    @Test
    void deveRetornar202QuandoLogForValido() throws Exception {
        LogDto logValido = new LogDto("Payment-API", "PROD", "INFO", "Pagamento processado","trace-123", "span-456", "user-99", null, LocalDateTime.now());

        mockMvc.perform(post("/api/logs/")
                .contentType(MediaType.APPLICATION_JSON)
                .header("x-api-key", "secret-password-123")
                .content(objectMapper.writeValueAsString(logValido)))
                .andExpect(status().isAccepted()).andExpect(content().string("Log enviado para fila"));

        verify(rabbitMQService, times(1)).sendMessage(any(LogDto.class));
    }

    @Test
    void deveRetornar400QuandoLogForInvalido() throws Exception {
        LogDto logInvalido = new LogDto("", "PROD", "INFO", "Mensagem",null, null, null, null, null);

        mockMvc.perform(post("/api/logs/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("x-api-key", "secret-password-123")
                        .content(objectMapper.writeValueAsString(logInvalido)))
                .andExpect(status().isBadRequest());

        verify(rabbitMQService, never()).sendMessage(any());
    }
}