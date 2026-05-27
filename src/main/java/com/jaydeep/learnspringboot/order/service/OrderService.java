package com.jaydeep.learnspringboot.order.service;

import org.springframework.stereotype.Service;

import com.jaydeep.learnspringboot.cart.service.CartService;
import com.jaydeep.learnspringboot.kafka.producer.OrderProducer;
import com.jaydeep.learnspringboot.order.controller.OrderCreatedEvent;
import com.jaydeep.learnspringboot.order.entity.OrderEntity;
import com.jaydeep.learnspringboot.order.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderProducer orderProducer;
    private final OrderRepository orderRepository;
    private final CartService cartService;

    public void checkout(Long userId) throws Exception {
        OrderEntity orderEntity = OrderEntity.builder().userId(userId).status("CREATED").totalAmount(500.0).build();

        orderRepository.save(orderEntity);

        orderProducer
                .publishOrderEvent(new OrderCreatedEvent(orderEntity.getId(), userId, orderEntity.getTotalAmount()));

        cartService.clearCart(userId);

    }
}
