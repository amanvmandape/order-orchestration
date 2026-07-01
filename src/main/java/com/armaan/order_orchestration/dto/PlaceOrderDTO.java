package com.armaan.order_orchestration.dto;

public record PlaceOrderDTO(
        Long userId,
        Long productId
) {
}
