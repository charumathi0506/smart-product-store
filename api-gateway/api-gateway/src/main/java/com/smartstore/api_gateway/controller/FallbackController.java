
package com.smartstore.api_gateway.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/products")
    public Map<String, String> productFallback() {
        return Map.of(
            "message", "Product Service is temporarily unavailable. Please try again later."
        );
    }
}
