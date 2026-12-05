/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.dto.request.sales;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Solicitud de creación de venta enviada a sales-api")
public class SaleCreationRequest {

    @Schema(description = "Identificador del cliente", example = "1", requiredMode = RequiredMode.REQUIRED)
    private Long customerId;

    @Schema(
            description = "Monto total calculado por store-manager",
            example = "15000",
            requiredMode = RequiredMode.REQUIRED)
    private Integer amount;

    @Schema(description = "Detalles de la venta", requiredMode = RequiredMode.REQUIRED)
    private List<SaleDetailRequest> details;
}
