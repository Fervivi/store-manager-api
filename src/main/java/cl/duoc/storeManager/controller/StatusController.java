/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.controller;

import cl.duoc.storeManager.client.CartClient;
import cl.duoc.storeManager.client.ProductClient;
import cl.duoc.storeManager.client.SalesClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
@Tag(name = "System", description = "Service monitoring & status")
public class StatusController {
    private final ProductClient productClient;
    private final CartClient cartClient;
    private final SalesClient salesClient;

    @GetMapping("/health")
    @Operation(summary = "Check service health", description = "Checks the Store Manager availability")
    public ResponseEntity<Map<String, String>> checkHealth() {
        return ResponseEntity.ok(Map.of("status", "OK", "service", "StoreManager"));
    }

    @GetMapping("/health/products")
    @Operation(summary = "Check the product-api health", description = "Checks the Product API availability")
    public Map<String, String> checkProductsHealth() {
        return productClient.getHealth();
    }

    @GetMapping("/health/carts")
    @Operation(summary = "Check the carts-api health", description = "Checks the Carts API availability")
    public Map<String, String> checkCartsHealth() {
        return cartClient.getHealth();
    }

    @GetMapping("/health/sales")
    @Operation(summary = "Check the sales-api health", description = "Checks the Sales API availability")
    public Map<String, String> checkSalesHealth() {
        return salesClient.getHealth();
    }
}
