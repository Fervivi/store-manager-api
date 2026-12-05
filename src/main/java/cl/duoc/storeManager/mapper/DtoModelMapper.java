/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.mapper;

import cl.duoc.storeManager.dto.request.CheckoutItemRequest;
import cl.duoc.storeManager.dto.request.CheckoutRequest;
import cl.duoc.storeManager.dto.request.product.ProductPurchaseItem;
import cl.duoc.storeManager.dto.request.product.ProductPurchaseRequest;
import cl.duoc.storeManager.dto.request.sales.SaleCreationRequest;
import cl.duoc.storeManager.dto.request.sales.SaleDetailRequest;
import cl.duoc.storeManager.dto.response.ProductResponseDto;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class DtoModelMapper {

    public ProductPurchaseRequest toProductPurchaseRequest(CheckoutRequest req) {
        List<ProductPurchaseItem> items = req.getItems().stream()
                .map(item -> new ProductPurchaseItem(item.getProductId(), item.getQuantity()))
                .toList();

        return new ProductPurchaseRequest(items);
    }

    public SaleCreationRequest toSaleCreationRequest(CheckoutRequest req, List<ProductResponseDto> products) {
        Map<Long, Integer> quantities = new LinkedHashMap<>();
        for (CheckoutItemRequest item : req.getItems()) {
            quantities.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }

        List<SaleDetailRequest> details = products.stream()
                .map(product -> SaleDetailRequest.builder()
                        .productId(product.getId())
                        .imageUrl(product.getImagen())
                        .description(product.getNombre())
                        .sku(product.getSku())
                        .quantity(quantities.get(product.getId()))
                        .unitPrice(product.getPrecio()
                                .setScale(0, RoundingMode.HALF_UP)
                                .intValueExact())
                        .build())
                .toList();

        long total = details.stream()
                .mapToLong(detail -> (long) detail.getUnitPrice() * detail.getQuantity())
                .sum();

        return SaleCreationRequest.builder()
                .customerId(req.getCustomerId())
                .amount(Math.toIntExact(total))
                .details(details)
                .build();
    }
}
