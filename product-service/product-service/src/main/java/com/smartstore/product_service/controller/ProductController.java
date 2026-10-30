
package com.smartstore.product_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @Value("${server.port}")
    private String serverPort;

    @GetMapping("/products")
    public Map<String, Object> getProducts() {

        List<Map<String, Object>> products = List.of(
            Map.of(
                "id", 101,
                "name", "Laptop",
                "price", 55000
            ),
            Map.of(
                "id", 102,
                "name", "Mobile",
                "price", 25000
            ),
            Map.of(
                "id", 103,
                "name", "Headphones",
                "price", 2000
            )
        );

        return Map.of(
            "servedByPort", serverPort,
            "products", products
        );
    }
}
