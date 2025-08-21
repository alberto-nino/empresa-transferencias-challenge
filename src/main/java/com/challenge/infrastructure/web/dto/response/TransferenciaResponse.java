package com.challenge.infrastructure.web.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de respuesta para transferencia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Informacion de transferencia")
public class TransferenciaResponse {

    @Schema(description = "ID unico de la transferencia", example = "1")
    private Long id;

    @Schema(description = "Importe de la transferencia", example = "1500.50")
    private BigDecimal importe;

    @Schema(description = "ID de la empresa", example = "1")
    private Long empresaId;

    @Schema(description = "Numero de cuenta debito", example = "1234567890123456")
    private String cuentaDebito;

    @Schema(description = "Numero de cuenta credito", example = "9876543210987654")
    private String cuentaCredito;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Fecha y hora de la transferencia", example = "2024-01-15T14:30:00")
    private LocalDateTime fechaTransferencia;
}