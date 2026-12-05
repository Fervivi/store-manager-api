/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.client;

import cl.duoc.storeManager.dto.request.cart.CartCreationRequest;
import cl.duoc.storeManager.dto.request.cart.CartItemCreationRequest;
import cl.duoc.storeManager.dto.request.cart.CartStatusUpdateRequest;
import cl.duoc.storeManager.dto.response.cart.CartResponse;
import cl.duoc.storeManager.dto.response.cart.NonDetailsCartResponse;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PatchExchange;
import org.springframework.web.service.annotation.PostExchange;

public interface CartClient {
    String base = "/api/v1/carts";

    @GetExchange("/api/v1/health")
    Map<String, String> getHealth();

    @GetExchange(base + "/{cartId}")
    CartResponse findCart(@PathVariable Long cartId);

    @GetExchange(base + "/customer/{customerId}")
    CartResponse findCustomerCart(@PathVariable Long customerId);

    @PostExchange(base)
    NonDetailsCartResponse createCart(@RequestBody CartCreationRequest req);

    @PostExchange(base + "/{cartId}/items")
    CartResponse addItem(@PathVariable Long cartId, @RequestBody CartItemCreationRequest req);

    @PatchExchange(base + "/{cartId}")
    NonDetailsCartResponse patchCartStatus(@PathVariable Long cartId, @RequestBody CartStatusUpdateRequest req);
}
