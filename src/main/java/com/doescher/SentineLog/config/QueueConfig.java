package com.doescher.SentineLog.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QueueConfig {

    public static final String QUEUE_NAME = "logs.ingestion.queue";
    public static final String DLQ_NAME = "logs.ingestion.dlq";
    public static final String DLQ_EXCHANGE_NAME = "sentinel-dlq-exchange";
    public static final String DLQ_ROUTING_KEY = "dlq.routing.key";

    @Bean
    public Queue dlqQueue(){
        return QueueBuilder.durable(DLQ_NAME).build();
    }

    @Bean
    public Queue logIngestionQueue(){
        return QueueBuilder.durable(QUEUE_NAME)
                .withArgument("x-dead-letter-exchange", DLQ_EXCHANGE_NAME)
                .withArgument("x-dead-letter-routing-key", DLQ_ROUTING_KEY)
                .build();
    }
}
