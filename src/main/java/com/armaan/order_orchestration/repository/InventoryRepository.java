package com.armaan.order_orchestration.repository;

import com.armaan.order_orchestration.entity.Inventory;
import com.armaan.order_orchestration.entity.InventoryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByStatus(InventoryStatus status);
}