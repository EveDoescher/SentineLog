package com.doescher.SentineLog.service;

import com.doescher.SentineLog.dto.LogDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Value("${sentinel.feature.email-enabled:true}")
    private boolean emailEnabled;

    @Autowired
    private JavaMailSender javaMailSender;

    @Async
    public void sendErrorAlert(LogDto logDto){

        try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setTo("admin@sentineLog.com");

            message.setSubject("ALERTA CRÍTICO: " + logDto.serviceName());

            message.setText("""
                ALERTA CRÍTICO: %s
                
                Ambiente: %s
                Serviço: %s
                Trace ID: %s
                
                Mensagem: %s
                
                Stack Trace: %s
                
                Data: %s
                Usuário: %s
                """.formatted(
                            logDto.serviceName(),
                            logDto.environment(),
                            logDto.serviceName(),
                            logDto.traceId() != null ? logDto.traceId() : "N/A",
                            logDto.message(),
                            logDto.stackTrace() != null ? logDto.stackTrace() : "Nenhum stacktrace fornecido.",
                            logDto.timestamp(),
                            logDto.userId() != null ? logDto.userId() : "N/A"
            ));
            javaMailSender.send(message);
            System.out.println("Email de alerta enviado com sucesso");
        } catch (Exception e) {
            System.err.println("Falha ao enviar o email: " + e.getMessage());
        }
    }
}
