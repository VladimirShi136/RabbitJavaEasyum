package ru.easyum.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ru.easyum.domain.Client;
import ru.easyum.domain.VerificationStatus;
import ru.easyum.services.RabbitMqService;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class RabbitMqListeners {

    private final RabbitMqService rabbitMqService;

    public RabbitMqListeners(RabbitMqService rabbitMqService) {
        this.rabbitMqService = rabbitMqService;
    }

    @RabbitListener(queues = "client.approval", ackMode = "AUTO")
    public void approveClient(Client client) throws Exception {
        log.info("[approvalService] получен клиент: {}", client);

        client.setVerificationStatus(getRandomStatus());
        TimeUnit.SECONDS.sleep(1); // имитация длительной проверки

        if (client.getVerificationStatus() == VerificationStatus.REJECTED) {
            log.warn("[approvalService] клиент ОТКЛОНЁН, отправляем в DLQ: {}", client);
            // Отправляем в DLQ напрямую
            rabbitMqService.sendToDeadLetterQueue(client);
            return; // Не бросаем исключение, сообщение будет подтверждено
        }

        // Статус OK – отправляем результат обратно в namedService
        log.info("[approvalService] клиент ОДОБРЕН, отправляем в namedService: {}", client);
        rabbitMqService.sendClientApprovedEvent(client);
    }

    private VerificationStatus getRandomStatus() {
        return new Random().nextBoolean()
                ? VerificationStatus.VERIFIED
                : VerificationStatus.REJECTED;
    }
}