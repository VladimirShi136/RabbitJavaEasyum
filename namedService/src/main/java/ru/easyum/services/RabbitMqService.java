package ru.easyum.services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ru.easyum.domain.Client;

@Service
public class RabbitMqService {

    public static final String MAIN_EXCHANGE = "main-exchange";

    private final RabbitTemplate rabbitTemplate;

    public RabbitMqService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Отправка клиента в approvalService
    public void sendClientToApproval(Client client) {
        rabbitTemplate.convertAndSend("clients.named_to_approval", client);
    }

    // Отправка клиента обратно в mainService
    public void sendClientToMainService(Client client) {
        rabbitTemplate.convertAndSend("clients.named_to_main", client);
    }
}