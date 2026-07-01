package com.armaan.order_orchestration.repository;

import com.armaan.order_orchestration.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}