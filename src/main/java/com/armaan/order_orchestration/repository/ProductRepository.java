package com.armaan.order_orchestration.repository;

import com.armaan.order_orchestration.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}