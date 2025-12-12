package com.doescher.SentineLog.service.consumer;

import com.doescher.SentineLog.dto.LogDto;
import com.doescher.SentineLog.entity.LogDocument;
import com.doescher.SentineLog.repositories.LogRepository;
import com.doescher.SentineLog.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogConsumerService {

    @Autowired
    private LogRepository logRepository;

    @Autowired
    private EmailService emailService;

    public void processarLog(LogDto logDto){
        LogDocument logDocument = new LogDocument();

        logDocument.setServiceName(logDto.serviceName());
        logDocument.setEnvironment(logDto.environment());
        logDocument.setLogLevel(logDto.logLevel());
        logDocument.setMessage(logDto.message());
        logDocument.setTraceId(logDto.traceId());
        logDocument.setSpanId(logDto.spanId());
        logDocument.setUserId(logDto.userId());
        logDocument.setStackTrace(logDto.stackTrace());
        logDocument.setTimestamp(logDto.timestamp());

        logRepository.save(logDocument);
        System.out.println("Log salvo com sucesso no banco de dados com o id: " + logDocument.getId());

        if ("ERROR".equalsIgnoreCase(logDto.logLevel()) && "PROD".equalsIgnoreCase(logDto.environment())){
            System.out.println("Erro na produção detectado! Enviando email alerta.");
            emailService.sendErrorAlert(logDto);
        }
    }

}
