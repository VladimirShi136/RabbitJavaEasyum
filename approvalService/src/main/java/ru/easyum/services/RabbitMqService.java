package ru.easyum.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ru.easyum.domain.Client;

@Slf4j
@Service
public class RabbitMqService {

    private final RabbitTemplate rabbitTemplate;

    public RabbitMqService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendClientApprovedEvent(Client client) {
        // Отправляем в namedService (через очередь client.named.out)
        rabbitTemplate.convertAndSend("client.exchange", "client.named.out", client);
        log.info("[approvalService] отправлен в namedService: {}", client);
    }

    public void sendToDeadLetterQueue(Client client) {
        // Отправляем в DLQ
        rabbitTemplate.convertAndSend("dead-letter-exchange", "", client);
        log.info("[approvalService] отправлен в DLQ: {}", client);
    }
}