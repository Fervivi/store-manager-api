/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.api;

import cl.duoc.storeManager.dto.request.CheckoutRequest;
import cl.duoc.storeManager.dto.response.ProductResponseDto;
import cl.duoc.storeManager.dto.response.sales.SaleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Tag(name = "Store Manager", description = "Operaciones de tienda, carritos, productos y ventas")
public interface StoreManagerApi {
    @GetMapping("/products/{productId}/validate")
    @Operation(
            summary = "Valida un producto",
            description =
                    "Consulta el microservicio de productos y valida que el producto exista, este activo y tenga stock disponible.")
    @ApiResponse(
            responseCode = "200",
            description = "Producto valido",
            content =
                    @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = ProductResponseDto.class)))
    @ApiResponse(
            responseCode = "409",
            description = "Producto no disponible (estado distinto de Activo) o sin stock",
            content = @Content(schema = @Schema(implementation = String.class)))
    public ProductResponseDto validateProduct(@PathVariable Long productId);

    @PostMapping("/sales")
    @Operation(
            summary = "Registrar una venta",
            description =
                    "Compra los productos en product-api (valida estado y stock y descuenta stock de forma atomica) y luego registra la venta en sales-api usando los precios y datos autoritativos del producto.")
    @ApiResponse(
            responseCode = "201",
            description = "Venta registrada correctamente",
            content =
                    @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = SaleResponse.class)))
    @ApiResponse(
            responseCode = "400",
            description = "Solicitud invalida",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(
            responseCode = "409",
            description = "Producto inactivo o sin stock suficiente",
            content = @Content(schema = @Schema(implementation = String.class)))
    public ResponseEntity<SaleResponse> checkout(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                            description =
                                    "Cliente y productos a comprar. Store Manager obtiene precios y datos desde product-api.",
                            required = true,
                            content =
                                    @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = CheckoutRequest.class),
                                            examples = @ExampleObject(name = "Checkout de ejemplo", value = """
                                                                    {
                                                                      "customerId": 1,
                                                                      "items": [
                                                                        { "productId": 10, "quantity": 2 }
                                                                      ]
                                                                    }
                                                                    """)))
                    @Valid
                    @org.springframework.web.bind.annotation.RequestBody
                    CheckoutRequest request);
}
