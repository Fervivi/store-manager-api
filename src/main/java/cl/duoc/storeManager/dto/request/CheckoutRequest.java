/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Solicitud de checkout de la tienda")
public class CheckoutRequest {

    @NotNull(message = "El cliente es obligatorio")
    @Positive(message = "El id del cliente debe ser positivo")
    @Schema(
            description = "Identificador del cliente que realiza la compra",
            example = "1",
            requiredMode = RequiredMode.REQUIRED)
    private Long customerId;

    @NotEmpty(message = "Debe incluir al menos un producto")
    @Valid
    @Schema(description = "Productos y cantidades a comprar", requiredMode = RequiredMode.REQUIRED)
    private List<CheckoutItemRequest> items;
}
