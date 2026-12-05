/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.dto.request.sales;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Detalle de venta enviado a sales-api")
public class SaleDetailRequest {

    @Schema(description = "Identificador del producto al momento del checkout", example = "1")
    private Long productId;

    @Schema(
            description = "URL de la imagen del producto al momento del checkout",
            example = "/img/productos/comida-perro.png")
    private String imageUrl;

    @Schema(
            description = "Descripción del producto",
            example = "Alimento premium",
            requiredMode = RequiredMode.REQUIRED)
    private String description;

    @Schema(description = "SKU del producto", example = "SKU-001", requiredMode = RequiredMode.REQUIRED)
    private String sku;

    @Schema(description = "Cantidad comprada", example = "2", requiredMode = RequiredMode.REQUIRED)
    private Integer quantity;

    @Schema(
            description = "Precio unitario autoritativo del producto",
            example = "7500",
            requiredMode = RequiredMode.REQUIRED)
    private Integer unitPrice;
}
