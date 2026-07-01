package com.armaan.order_orchestration.controller;

import com.armaan.order_orchestration.repository.ProductRepository;
import com.armaan.order_orchestration.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public ResponseEntity<String> addProducts(@RequestBody String title)
    {
        Product product = new Product();
        product.setTitle(title);
        productRepository.save(product);

        return ResponseEntity.ok("Product added successfully!");
    }
}
