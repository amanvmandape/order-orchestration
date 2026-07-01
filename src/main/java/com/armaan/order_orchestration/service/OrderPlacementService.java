package com.armaan.order_orchestration.service;

import com.armaan.order_orchestration.component.InventoryManager;
import com.armaan.order_orchestration.dto.PlaceOrderDTO;
import com.armaan.order_orchestration.dto.event.OrderRecievedEvent;
import com.armaan.order_orchestration.entity.Inventory;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class OrderPlacementService {
    private final InventoryManager inventoryManager;
    private final ApplicationEventPublisher eventPublisher;

    public void placeOrder(PlaceOrderDTO dto)
    {
        log.info("Order Processing");
        //Caffeine cache popping an inventory
        Inventory inventory = inventoryManager.bookInventory(dto.productId());


        //Triggering an order recieved event
        OrderRecievedEvent orderRecievedEvent = new OrderRecievedEvent(dto.userId(), dto.productId(), inventory);
        eventPublisher.publishEvent(orderRecievedEvent);

    }

}
