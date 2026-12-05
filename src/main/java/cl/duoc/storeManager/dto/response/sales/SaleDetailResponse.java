/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.dto.response.sales;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Detalle de una venta")
public class SaleDetailResponse {

    @Schema(description = "Identificador del detalle", example = "1")
    private Long id;

    @Schema(description = "Identificador del producto al momento del checkout", example = "1")
    private Long productId;

    @Schema(
            description = "URL de la imagen del producto al momento del checkout",
            example = "/img/productos/comida-perro.png")
    private String imageUrl;

    @Schema(description = "Descripción del producto", example = "Alimento premium")
    private String description;

    @Schema(description = "SKU del producto", example = "SKU-001")
    private String sku;

    @Schema(description = "Cantidad comprada", example = "2")
    private Integer quantity;

    @Schema(description = "Precio unitario", example = "7500")
    private Integer unitPrice;
}
