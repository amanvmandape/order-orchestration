package com.armaan.order_orchestration.component;

import com.armaan.order_orchestration.entity.Inventory;
import com.armaan.order_orchestration.entity.InventoryStatus;
import com.armaan.order_orchestration.repository.InventoryRepository;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class InventoryManager {

    private final InventoryRepository inventoryRepository;

    private final Cache<Long, List<Inventory>> inventoryCache = Caffeine.newBuilder()
            .initialCapacity(100)
            .build();


    @EventListener(ApplicationReadyEvent.class)
    public void loadInventory() {
        List<Inventory> inventoryList = inventoryRepository.findByStatus(InventoryStatus.AVAILABLE);

        Map<Long, List<Inventory>> groupedInventoryList = inventoryList.stream().collect(Collectors.groupingBy(inventory -> inventory.getProductId()));

        for (Long productId : groupedInventoryList.keySet()) {
            inventoryCache.asMap().put(productId, groupedInventoryList.get(productId));
        }
        log.info("Product Inventory loaded in Cache");
    }

    public Inventory bookInventory(Long productId) {
        List<Inventory> inventoryList = inventoryCache.asMap().get(productId);

        Inventory first = inventoryList
                .stream()
                .filter(inv -> inv.getStatus() == InventoryStatus.AVAILABLE)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Inventory out of stock for product with id: " + productId));

        return first;

    }

    public void removeInventory(Long productId, Inventory inventory) {
        List<Inventory> inventoryList = inventoryCache.asMap().get(productId);
        inventoryList.remove(inventory);
        inventory.setStatus(InventoryStatus.RESERVED);
        inventoryRepository.save(inventory);
    }
}
