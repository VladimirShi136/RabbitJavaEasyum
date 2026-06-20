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

    @Bean
    public Queue namedInQueue() {
        return QueueBuilder.durable("client.named.in").build();
    }

    @Bean
    public Binding bindingNamedIn(Queue namedInQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(namedInQueue).to(clientExchange).with("client.named.in");
    }

    @Bean
    public Queue namedOutQueue() {
        return QueueBuilder.durable("client.named.out").build();
    }

    @Bean
    public Binding bindingNamedOut(Queue namedOutQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(namedOutQueue).to(clientExchange).with("client.named.out");
    }

    @Bean
    public Queue approvalQueue() {
        return QueueBuilder.durable("client.approval").build();
    }

    @Bean
    public Binding bindingApproval(Queue approvalQueue, TopicExchange clientExchange) {
        return BindingBuilder.bind(approvalQueue).to(clientExchange).with("client.approval");
    }
}