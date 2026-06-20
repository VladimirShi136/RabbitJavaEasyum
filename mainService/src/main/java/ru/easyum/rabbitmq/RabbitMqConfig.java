package ru.easyum.rabbitmq;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Bean
    public TopicExchange clientExchange() {
        return new TopicExchange("client.exchange", true, false);
    }

    /* ----------  Named Service queues  ---------- */
    @Bean
    public Queue namedInQueue() {
        return QueueBuilder.durable("client.named.in").build();
    }

    @Bean
    public Queue namedOutQueue() {
        return QueueBuilder.durable("client.named.out").build();
    }

    /* ----------  Approval queue  ---------- */
    @Bean
    public Queue approvalQueue() {
        return QueueBuilder.durable("client.approval").build();
    }

    /* ----------  Result queue (с dead‑letter) ---------- */
    @Bean
    public Queue resultQueue() {
        return QueueBuilder.durable("client.result")
                .withArgument("x-dead-letter-exchange", "dead-letter-exchange")
                .build();
    }

    /* ----------  Dead‑letter infrastructure ---------- */
    @Bean
    public FanoutExchange deadLetterExchange() {
        return new FanoutExchange("dead-letter-exchange");
    }

    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable("client.dlq").build();
    }

    /* ----------  Bindings ---------- */
    @Bean
    public Binding bindingNamedIn(Queue namedInQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(namedInQueue).to(clientExchange).with("client.named.in");
    }

    @Bean
    public Binding bindingNamedOut(Queue namedOutQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(namedOutQueue).to(clientExchange).with("client.named.out");
    }

    @Bean
    public Binding bindingApproval(Queue approvalQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(approvalQueue).to(clientExchange).with("client.approval");
    }

    @Bean
    public Binding bindingResult(Queue resultQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(resultQueue).to(clientExchange).with("client.result");
    }

    @Bean
    public Binding bindingDlq(Queue deadLetterQueue, FanoutExchange deadLetterExchange) {
        return BindingBuilder.bind(deadLetterQueue).to(deadLetterExchange);
    }
}