package com.armaan.order_orchestration.controller;

import com.armaan.order_orchestration.dto.PlaceOrderDTO;
import com.armaan.order_orchestration.service.OrderPlacementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class PlaceOrderController {

    private final OrderPlacementService orderPlacementService;

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody PlaceOrderDTO dto)
    {
        orderPlacementService.placeOrder(dto);

        return ResponseEntity.ok("Order created. Your order will be processed soon");
    }
}
