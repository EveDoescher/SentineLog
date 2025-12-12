package com.doescher.SentineLog.config;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.BeanRegistrarDslMarker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExchangeConfig {

    public static final String EXCHANGE_NAME = "sentinel-logs-exchange";
    public static final String ROUTING_KEY = "log.created";

    @Autowired
    private Queue logIngestionQueue;
    @Autowired
    private Queue dlqQueue;

    @Bean
    public Exchange logExchange(){
        return ExchangeBuilder.directExchange(EXCHANGE_NAME).build();
    }

    @Bean
    public Binding bindingLogs(){
        return BindingBuilder.bind(logIngestionQueue).to(logExchange()).with(ROUTING_KEY).noargs();
    }

    @Bean
    public Exchange dlqExchange() {
        return ExchangeBuilder.directExchange(QueueConfig.DLQ_EXCHANGE_NAME).build();
    }

    @Bean
    public Binding bindingDlq(){
        return BindingBuilder.bind(dlqQueue).to(dlqExchange()).with(QueueConfig.DLQ_ROUTING_KEY).noargs();
    }
}
