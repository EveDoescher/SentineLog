package com.doescher.SentineLog.consumer;

import com.doescher.SentineLog.config.QueueConfig;
import com.doescher.SentineLog.dto.LogDto;
import com.doescher.SentineLog.service.consumer.LogConsumerService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class QueueListener {

    @Autowired
    private LogConsumerService logConsumerService;

    @RabbitListener(queues = QueueConfig.QUEUE_NAME)
    public void listener(LogDto logDto){

        logConsumerService.processarLog(logDto);
    }
}
