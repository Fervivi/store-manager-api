/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.controller;

import cl.duoc.storeManager.api.StoreManagerApi;
import cl.duoc.storeManager.dto.request.CheckoutRequest;
import cl.duoc.storeManager.dto.response.ProductResponseDto;
import cl.duoc.storeManager.dto.response.sales.SaleResponse;
import cl.duoc.storeManager.service.StoreManagerService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/store-manager")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class StoreManagerController implements StoreManagerApi {
    private final StoreManagerService storeManagerService;

    @Override
    @GetMapping("/validate/product/{productId}")
    public ProductResponseDto validateProduct(@PathVariable Long productId) {
        return storeManagerService.validateProduct(productId);
    }

    @Override
    @PostMapping("/checkout")
    public ResponseEntity<SaleResponse> checkout(CheckoutRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(storeManagerService.checkout(request));
    }
}
