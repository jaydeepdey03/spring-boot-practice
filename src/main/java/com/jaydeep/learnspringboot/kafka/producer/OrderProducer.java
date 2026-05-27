package com.jaydeep.learnspringboot.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.jaydeep.learnspringboot.order.controller.OrderCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishOrderEvent(OrderCreatedEvent event) {
        kafkaTemplate.send("order-created", event);
    }
}
