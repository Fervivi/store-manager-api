/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.dto.response.sales;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Venta registrada en sales-api")
public class SaleResponse {

    @Schema(description = "Identificador de la venta", example = "1")
    private Long id;

    @Schema(description = "Identificador del cliente", example = "1")
    private Long customerId;

    @Schema(description = "Monto total de la venta", example = "15000")
    private Integer amount;

    @Schema(description = "Estado actual de la venta", example = "PENDING")
    private String status;

    @Schema(description = "Detalles de la venta")
    private List<SaleDetailResponse> details;

    @Schema(description = "Fecha de creación", example = "2026-06-23T21:04:00")
    private LocalDateTime createdAt;

    @Schema(description = "Fecha de última actualización", example = "2026-06-23T21:04:00")
    private LocalDateTime updatedAt;

    @Schema(description = "Fecha de eliminación lógica, null si está activa")
    private LocalDateTime deletedAt;
}
