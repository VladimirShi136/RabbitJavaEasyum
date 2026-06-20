package ru.easyum.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import ru.easyum.domain.Client;
import ru.easyum.domain.VerificationStatus;
import ru.easyum.services.ClientService;

@Slf4j
@Component
public class RabbitMqListeners {

    private final ClientService clientService;
    private final RabbitTemplate rabbitTemplate;

    public RabbitMqListeners(ClientService clientService,
                             RabbitTemplate rabbitTemplate) {
        this.clientService = clientService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "${rabbitmq.queues.result.out}")   // client.result
    public void handleFinalResult(Client client) {
        log.info("[mainService] получен результат: {}", client);
        if (client.getVerificationStatus() == VerificationStatus.REJECTED) {
            log.warn("[mainService] клиент отклонён → удаляем (id={})", client.getId());
            if (client.getId() != null) {
                clientService.deleteById(client.getId());
            }
        } else {
            log.info("[mainService] клиент одобрен → сохраняем (id={})", client.getId());
            clientService.save(client);
        }
    }

    @RabbitListener(queues = "${rabbitmq.queues.dlq.name}")   // client.dlq
    public void handleDlq(Client client) {
        log.warn("[mainService] получено сообщение из DLQ, переотправляем в namedService: {}", client);
        rabbitTemplate.convertAndSend("client.exchange", "client.named.in", client);
    }
}