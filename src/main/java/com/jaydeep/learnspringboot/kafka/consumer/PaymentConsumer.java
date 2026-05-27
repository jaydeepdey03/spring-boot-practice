package com.jaydeep.learnspringboot.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.jaydeep.learnspringboot.order.controller.OrderCreatedEvent;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentConsumer {
    @KafkaListener(groupId = "payment-group", topics = "order-created")
    public void consume(OrderCreatedEvent event) {
        log.info("Processing payment for order {}", event.getOrderId());
    }
}
