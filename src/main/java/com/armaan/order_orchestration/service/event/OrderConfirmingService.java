package com.armaan.order_orchestration.service.event;

import com.armaan.order_orchestration.component.InventoryManager;
import com.armaan.order_orchestration.dto.event.OrderRecievedEvent;
import com.armaan.order_orchestration.entity.Order;
import com.armaan.order_orchestration.entity.OrderStatus;
import com.armaan.order_orchestration.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderConfirmingService {
    private final OrderRepository orderRepository;
    private final InventoryManager inventoryManager;

    @EventListener
    @Async
    public void handleOrderRecieved(OrderRecievedEvent event) {

        try {
            // Pause execution for 3000 milliseconds (3 seconds)
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            // Restore interrupted status (best practice for thread management)
            Thread.currentThread().interrupt();
        }

        log.info("Creating Order");
        Order order = new Order();

        order.setUserId(event.userId());
        order.setInventoryId(event.inventory().getId());
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);

        inventoryManager.removeInventory(event.productId(), event.inventory());

        log.info("Order Created");

    }
}
