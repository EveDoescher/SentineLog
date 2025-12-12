package com.doescher.SentineLog.service;

import com.doescher.SentineLog.config.ExchangeConfig;
import com.doescher.SentineLog.dto.LogDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMessage(LogDto logDto){
        //Adicionar futuramente validação de mensagem vazia e etc..
        rabbitTemplate.convertAndSend(ExchangeConfig.EXCHANGE_NAME, ExchangeConfig.ROUTING_KEY, logDto);
    }
}
