package ru.easyum.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ru.easyum.domain.Client;
import ru.easyum.services.ClientEnrichmentService;

@Slf4j
@Component
public class RabbitMqListeners {

    private final ClientEnrichmentService enrichmentService;

    public RabbitMqListeners(ClientEnrichmentService enrichmentService) {
        this.enrichmentService = enrichmentService;
    }

    @RabbitListener(queues = "${rabbitmq.queues.named.in}")
    public void receiveFromMain(Client client) {
        log.info("[namedService] получен от MainService: {}", client);
        enrichmentService.enrichAndForward(client);
    }

    @RabbitListener(queues = "${rabbitmq.queues.named.out}")
    public void receiveFromApproval(Client client) {
        log.info("[namedService] получен от ApprovalService: {}", client);
        // логируем и передаём дальше в mainService
        enrichmentService.forwardResult(client);
    }
}