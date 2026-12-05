/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.dto.request.product;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Solicitud de compra enviada a product-api")
public class ProductPurchaseRequest {

    @NotEmpty(message = "Debe incluir al menos un producto")
    @Valid
    @Schema(description = "Productos y cantidades a comprar", requiredMode = RequiredMode.REQUIRED)
    private List<ProductPurchaseItem> items;
}
