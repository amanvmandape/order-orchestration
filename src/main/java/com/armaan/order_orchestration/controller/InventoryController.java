package com.armaan.order_orchestration.controller;

import com.armaan.order_orchestration.entity.Inventory;
import com.armaan.order_orchestration.entity.InventoryStatus;
import com.armaan.order_orchestration.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {

    private  final InventoryRepository inventoryRepository;

    @PostMapping("/{productId}")
    public ResponseEntity<String> addInventory(@PathVariable Long productId)
    {
        Inventory inventory = new Inventory();
        inventory.setProductId(productId);
        inventory.setStatus(InventoryStatus.AVAILABLE);
        inventoryRepository.save(inventory);

        log.info("Order Received");
        return ResponseEntity.ok("Inventory added successfully for product: "+ productId);
    }
}
