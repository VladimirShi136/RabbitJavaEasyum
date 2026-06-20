package ru.easyum.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ru.easyum.domain.Client;

@Slf4j
@Service
public class ClientEnrichmentService {

    private final RabbitTemplate rabbitTemplate;

    public ClientEnrichmentService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enrichAndForward(Client client) {
        // обогащение - добавляем префикс к имени
        String original = client.getName();
        client.setName("ENRICHED_" + original);
        log.info("[namedService] обогащённый клиент: {}", client);
        // отправляем дальше в approvalService
        rabbitTemplate.convertAndSend("client.exchange", "client.approval", client);
    }

    public void forwardResult(Client client) {
        log.info("[namedService] пересылаем результат в mainService: {}", client);
        // отправляем в очередь, которую слушает mainService
        rabbitTemplate.convertAndSend("client.exchange", "client.result", client);
    }
}