package com.doescher.SentineLog.service.consumer;

import com.doescher.SentineLog.dto.LogDto;
import com.doescher.SentineLog.entity.LogDocument;
import com.doescher.SentineLog.repositories.LogRepository;
import com.doescher.SentineLog.service.EmailService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LogConsumerServiceTest {

    @Mock
    private LogRepository logRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private LogConsumerService service;

    @Test
    void deveSalvarLogMasNaoEnviarEmailQuandoForInfo(){
        LogDto logInfo = new LogDto("TesteAPI", "PROD", "INFO", "Tudo certo","trace-1", "span-1", "user-1", null, LocalDateTime.now());

        service.processarLog(logInfo);

        verify(logRepository, times(1)).save(any(LogDocument.class));
        verify(emailService, never()).sendErrorAlert(any());
    }

    @Test
    void deveSalvarLogMasNaoEnviarEmailQuandoForErrorEmDev(){
        LogDto logDev = new LogDto("TesteAPI", "DEV", "ERROR", "Erro de teste","trace-1", "span-1", "user-1", "Stack...", LocalDateTime.now());

        service.processarLog(logDev);

        verify(logRepository, times(1)).save(any(LogDocument.class));
        verify(emailService, never()).sendErrorAlert(any());
    }

    @Test
    void deveSalvarEEnviarEmailQuandoForErrorEmProd(){
        LogDto logCrit = new LogDto("TesteAPI", "PROD", "ERROR", "Falha Crítica","trace-1", "span-1", "user-1", "Stack...", LocalDateTime.now());

        service.processarLog(logCrit);

        verify(logRepository, times(1)).save(any(LogDocument.class));
        verify(emailService, times(1)).sendErrorAlert(logCrit);
    }
}