package com.doescher.SentineLog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;

@Schema(description = "Objeto de transporte para ingestão de logs")
public record LogDto(

        @Schema(description = "Nome do microsserviço de origem", example = "Payment-API")
        @NotBlank(message = "O nome do serviço é obrigatório")
        String serviceName,

        @Schema(description = "Ambiente de execução", example = "PROD", allowableValues = {"DEV", "HML", "PROD"})
        @NotBlank(message = "O ambiente é obrigatório")
        @Pattern(regexp = "DEV|HML|PROD", message = "Ambiente deve ser DEV, HML ou PROD")
        String environment,

        @Schema(description = "Nível de severidade do log", example = "ERROR", allowableValues = {"INFO", "WARN", "ERROR"})
        @NotBlank
        @Pattern(regexp = "INFO|WARN|ERROR", message = "O nível deve ser INFO, WARN ou ERROR")
        String logLevel,

        @Schema(description = "Mensagem descritiva do evento", example = "Timeout ao conectar no gateway de pagamento")
        @NotBlank
        String message,

        @Schema(description = "UUID único para rastreamento distribuído (Correlation ID)", example = "a1b2c3d4-e5f6-7890")
        String traceId,

        @Schema(description = "ID do span/passo atual (Opcional)", example = "b98765")
        String spanId,

        @Schema(description = "ID do usuário logado (se houver)", example = "user_12345")
        String userId,

        @Schema(description = "Stacktrace completo do erro Java (Apenas para ERROR)", example = "java.lang.NullPointerException at com.payment...")
        String stackTrace,

        @Schema(description = "Data/Hora do evento em UTC", example = "2025-12-11T22:00:00Z")
        LocalDateTime timestamp
) {

    public LogDto {
        if(timestamp == null){
            timestamp = LocalDateTime.now();
        }
    }
}
