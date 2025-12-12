package com.doescher.SentineLog.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "logs")
public class LogDocument {

    @Id
    private String id;
    @Indexed
    private String serviceName;
    private String environment;
    private String logLevel;
    private String message;
    @Indexed
    private String traceId;
    private String spanId;
    private String userId;
    private String stackTrace;
    private LocalDateTime timestamp;
    private LocalDateTime receivedAt = LocalDateTime.now();
}
