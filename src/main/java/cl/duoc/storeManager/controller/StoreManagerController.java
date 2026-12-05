/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.controller;

import cl.duoc.storeManager.dto.request.CheckoutRequest;
import cl.duoc.storeManager.dto.response.ProductResponseDto;
import cl.duoc.storeManager.dto.response.sales.SaleResponse;
import cl.duoc.storeManager.service.StoreManagerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/store-manager")
@RequiredArgsConstructor
@Tag(name = "Store Manager", description = "Operaciones de tienda, carritos, productos y ventas")
@SecurityRequirement(name = "bearerAuth")
public class StoreManagerController {
    private final StoreManagerService storeManagerService;

    @GetMapping("/health")
    @Operation(
            summary = "Verifica el estado del microservicio",
            description = "Endpoint publico para comprobar que Store Manager esta disponible.")
    @ApiResponse(responseCode = "200", description = "Microservicio disponible")
    public String health() {
        return "StoreManager funcionando correctamente";
    }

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
    @ApiResponse(responseCode = "401", description = "Token JWT ausente o invalido")
    @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(
            responseCode = "500",
            description = "Error interno del microservicio",
            content = @Content(schema = @Schema(implementation = String.class)))
    public ProductResponseDto validateProduct(
            @Parameter(description = "ID del producto", example = "1") @PathVariable Long productId) {

        return storeManagerService.validateProduct(productId);
    }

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
            responseCode = "401",
            description = "Token JWT ausente o invalido",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(
            responseCode = "404",
            description = "Producto no encontrado",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(
            responseCode = "409",
            description = "Producto inactivo o sin stock suficiente",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(
            responseCode = "500",
            description = "Error interno del microservicio",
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
                    @RequestBody
                    CheckoutRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED).body(storeManagerService.checkout(request));
    }

    @GetMapping("/sales/{id}")
    @Operation(summary = "Obtener una venta por ID", description = "Consulta una venta especifica en sales-api.")
    @ApiResponse(
            responseCode = "200",
            description = "Venta encontrada",
            content =
                    @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = SaleResponse.class)))
    @ApiResponse(responseCode = "401", description = "Token JWT ausente o invalido")
    @ApiResponse(
            responseCode = "404",
            description = "Venta no encontrada",
            content = @Content(schema = @Schema(implementation = String.class)))
    @ApiResponse(
            responseCode = "500",
            description = "Error interno del microservicio",
            content = @Content(schema = @Schema(implementation = String.class)))
    public ResponseEntity<SaleResponse> findSale(
            @Parameter(description = "ID de la venta", example = "1") @PathVariable Long id) {

        return ResponseEntity.ok(storeManagerService.findSale(id));
    }

    @GetMapping("/sales/customer/{customerId}")
    @Operation(
            summary = "Listar ventas de un cliente",
            description = "Consulta en sales-api el historial de ventas no eliminadas de un cliente.")
    @ApiResponse(
            responseCode = "200",
            description = "Historial de ventas del cliente",
            content =
                    @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            array = @ArraySchema(schema = @Schema(implementation = SaleResponse.class))))
    @ApiResponse(responseCode = "401", description = "Token JWT ausente o invalido")
    @ApiResponse(
            responseCode = "500",
            description = "Error interno del microservicio",
            content = @Content(schema = @Schema(implementation = String.class)))
    public ResponseEntity<List<SaleResponse>> findSalesByCustomer(
            @Parameter(description = "ID del cliente", example = "1") @PathVariable Long customerId) {

        return ResponseEntity.ok(storeManagerService.findSalesByCustomer(customerId));
    }
}
