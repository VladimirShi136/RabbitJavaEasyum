package ru.easyum.services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ru.easyum.domain.Client;

@Service
public class RabbitMqService {

    private final RabbitTemplate rabbitTemplate;

    public RabbitMqService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendClientToNamed(Client client) {
        rabbitTemplate.convertAndSend("client.exchange", "client.named.in", client);
        System.out.println("[mainService] отправлен в namedService: " + client);
    }
}