package com.challenge.infrastructure.web.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

/**
 * DTO de respuesta para empresa
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Informacion de empresa")
public class EmpresaResponse {

    @Schema(description = "ID unico de la empresa", example = "1")
    private Long id;

    @Schema(description = "CUIT de la empresa", example = "20123456789")
    private String cuit;

    @Schema(description = "Razon social de la empresa", example = "Empresa Ejemplo S.A.")
    private String razonSocial;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(description = "Fecha y hora de adhesion", example = "2024-01-15T10:30:00")
    private LocalDateTime fechaAdhesion;
}