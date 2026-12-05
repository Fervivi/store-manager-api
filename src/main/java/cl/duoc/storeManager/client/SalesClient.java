/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.client;

import cl.duoc.storeManager.dto.request.sales.SaleCreationRequest;
import cl.duoc.storeManager.dto.response.sales.SaleResponse;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

public interface SalesClient {
    String base = "/api/v1/sales";

    @GetExchange("/api/v1/health")
    Map<String, String> getHealth();

    @GetExchange(base + "/{id}")
    SaleResponse findSale(@PathVariable Long id);

    @GetExchange(base)
    List<SaleResponse> findAllSales();

    @GetExchange(base + "/customer/{customerId}")
    List<SaleResponse> findSalesByCustomer(@PathVariable Long customerId);

    @PostExchange(base)
    SaleResponse saveSale(@RequestBody SaleCreationRequest req);

    @DeleteExchange(base + "/{id}")
    void deleteSale(@PathVariable Long id);
}
