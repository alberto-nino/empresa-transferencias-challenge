package com.challenge.infrastructure.web.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * DTO de respuesta para errores de validacion
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta de error con detalles de validacion")
public class ErrorResponse {

    @Schema(description = "Codigo de error", example = "VALIDATION_ERROR")
    private String code;

    @Schema(description = "Mensaje principal del error", example = "Error de validacion")
    private String message;

    @Schema(description = "Lista de errores especificos")
    private List<FieldError> fieldErrors;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Error especifico de campo")
    public static class FieldError {

        @Schema(description = "Nombre del campo", example = "cuit")
        private String field;

        @Schema(description = "Valor rechazado", example = "123")
        private Object rejectedValue;

        @Schema(description = "Mensaje de error", example = "El CUIT debe tener 11 digitos")
        private String message;
    }
}