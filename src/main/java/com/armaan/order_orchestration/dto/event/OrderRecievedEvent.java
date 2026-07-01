package com.armaan.order_orchestration.dto.event;


import com.armaan.order_orchestration.entity.Inventory;

public record OrderRecievedEvent(
        Long userId,
        Long productId,
        Inventory inventory
) {
}
