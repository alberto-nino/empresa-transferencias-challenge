package com.challenge.infrastructure.web.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * DTO para solicitud de adhesión de empresa
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos para adhesion de empresa")
public class EmpresaAdhesionRequest {

    @NotBlank(message = "El CUIT es requerido")
    @Pattern(regexp = "\\d{11}", message = "El CUIT debe tener 11 digitos numericos")
    @Schema(description = "CUIT de la empresa", example = "20123456789", required = true)
    private String cuit;

    @NotBlank(message = "La razon social es requerida")
    @Size(max = 255, message = "La razon social no puede exceder 255 caracteres")
    @Schema(description = "Razon social de la empresa", example = "Empresa Ejemplo S.A.", required = true)
    private String razonSocial;
}