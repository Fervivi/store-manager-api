/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.service;

import cl.duoc.storeManager.client.ProductClient;
import cl.duoc.storeManager.client.SalesClient;
import cl.duoc.storeManager.dto.request.CheckoutRequest;
import cl.duoc.storeManager.dto.request.product.ProductPurchaseRequest;
import cl.duoc.storeManager.dto.request.sales.SaleCreationRequest;
import cl.duoc.storeManager.dto.response.ProductResponseDto;
import cl.duoc.storeManager.dto.response.sales.SaleResponse;
import cl.duoc.storeManager.exception.ProductNotAvailableException;
import cl.duoc.storeManager.exception.ResourceNotFoundException;
import cl.duoc.storeManager.mapper.DtoModelMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class StoreManagerService {

    private static final String ACTIVE_STATE = "Activo";

    private final ProductClient productClient;
    private final SalesClient salesClient;
    private final DtoModelMapper mapper;

    public ProductResponseDto validateProduct(Long productId) {
        ProductResponseDto product = productClient.getProductById(productId);

        if (product == null) {
            throw new ResourceNotFoundException("Producto no encontrado con ID: " + productId);
        }

        if (!ACTIVE_STATE.equalsIgnoreCase(product.getEstado())) {
            throw new ProductNotAvailableException(
                    "El producto no está disponible (estado: " + product.getEstado() + ")");
        }

        if (product.getStock() == null || product.getStock() <= 0) {
            throw new ProductNotAvailableException("El producto no tiene stock disponible");
        }

        return product;
    }

    public SaleResponse checkout(CheckoutRequest req) {
        log.info("Starting checkout for customer: {}", req.getCustomerId());
        long startTime = System.currentTimeMillis();

        ProductPurchaseRequest purchaseRequest = mapper.toProductPurchaseRequest(req);
        List<ProductResponseDto> products = productClient.purchase(purchaseRequest);

        SaleCreationRequest saleRequest = mapper.toSaleCreationRequest(req, products);
        SaleResponse sale = salesClient.saveSale(saleRequest);

        log.info(
                "Completed checkout for customer: {} in {} ms. Sale id: {}",
                req.getCustomerId(),
                System.currentTimeMillis() - startTime,
                sale.getId());

        return sale;
    }

    public SaleResponse findSale(Long id) {
        SaleResponse sale = salesClient.findSale(id);

        if (sale == null) {
            throw new ResourceNotFoundException("Venta no encontrada con ID: " + id);
        }

        return sale;
    }

    public List<SaleResponse> findSalesByCustomer(Long customerId) {
        return salesClient.findSalesByCustomer(customerId);
    }
}
