
package com.smartstore.inventory_service.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    @GetMapping("/inventory/{productId}")
    public Map<String, Object> getInventory(
            @PathVariable int productId) {

        return Map.of(
            "productId", productId,
            "productName", productId == 101 ? "Laptop" : "Unknown Product",
            "quantity", productId == 101 ? 10 : 0,
            "inStock", productId == 101
        );
    }
}
