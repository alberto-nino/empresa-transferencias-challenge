package com.challenge.infrastructure.web.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * DTO para solicitud de registro de transferencia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos para registro de transferencia")
public class TransferenciaRequest {

    @NotNull(message = "El importe es requerido")
    @DecimalMin(value = "0.01", message = "El importe debe ser mayor a cero")
    @Schema(description = "Importe de la transferencia", example = "1500.50", required = true)
    private BigDecimal importe;

    @NotNull(message = "El ID de empresa es requerido")
    @Schema(description = "ID de la empresa que realiza la transferencia", example = "1", required = true)
    private Long empresaId;

    @NotBlank(message = "La cuenta debito es requerida")
    @Size(min = 10, max = 50, message = "La cuenta debito debe tener entre 10 y 50 caracteres")
    @Schema(description = "Numero de cuenta debito", example = "1234567890123456", required = true)
    private String cuentaDebito;

    @NotBlank(message = "La cuenta credito es requerida")
    @Size(min = 10, max = 50, message = "La cuenta credito debe tener entre 10 y 50 caracteres")
    @Schema(description = "Numero de cuenta credito", example = "9876543210987654", required = true)
    private String cuentaCredito;
}