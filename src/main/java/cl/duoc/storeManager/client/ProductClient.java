/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.client;

import cl.duoc.storeManager.dto.request.product.ProductPurchaseRequest;
import cl.duoc.storeManager.dto.response.ProductResponseDto;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

public interface ProductClient {
    String base = "/api/v1/products";

    @GetExchange("/api/v1/health")
    Map<String, String> getHealth();

    @GetExchange(base + "/{id}")
    ProductResponseDto getProductById(@PathVariable Long id);

    @PostExchange(base + "/purchase")
    List<ProductResponseDto> purchase(@RequestBody ProductPurchaseRequest req);
}
