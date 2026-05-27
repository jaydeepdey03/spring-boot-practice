package com.jaydeep.learnspringboot.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jaydeep.learnspringboot.order.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

}
