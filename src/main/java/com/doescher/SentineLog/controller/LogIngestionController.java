package com.doescher.SentineLog.controller;

import com.doescher.SentineLog.dto.LogDto;
import com.doescher.SentineLog.service.RabbitMQService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/logs")
@Tag(name = "Ingestão", description = "Endpoints para recebimento de logs")
public class LogIngestionController {

    @Autowired
    private RabbitMQService rabbitMQService;

    @Operation(summary = "Envia um novo log", description = "Recebe um log estruturado, valida e enfileira para processamento assíncrono.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Log aceito e enfileirado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (ex: Campo obrigatório faltando)"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor de filas")
    })
    @PostMapping("/")
    public ResponseEntity<String> sendMessage(@RequestBody @Valid LogDto logDto) {
        rabbitMQService.sendMessage(logDto);
        return ResponseEntity.accepted().body("Log enviado para fila");
    }
}