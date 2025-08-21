package com.challenge.infrastructure.web.controller;

import com.challenge.domain.model.Transferencia;
import com.challenge.domain.port.in.TransferenciaUseCasePort;
import com.challenge.infrastructure.web.dto.request.TransferenciaRequest;
import com.challenge.infrastructure.web.dto.response.ApiResponse;
import com.challenge.infrastructure.web.dto.response.TransferenciaResponse;
import com.challenge.infrastructure.web.mapper.TransferenciaWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/transferencias")
@RequiredArgsConstructor
@Validated
@Tag(name = "Transferencias", description = "Operaciones relacionadas con transferencias bancarias")
public class TransferenciaController {

    private final TransferenciaUseCasePort transferenciaUseCase;
    private final TransferenciaWebMapper mapper;

    @Operation(
            summary = "Registrar nueva transferencia",
            description = "Registra una nueva transferencia bancaria para una empresa"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Transferencia registrada exitosamente",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Datos de entrada invalidos"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Empresa no encontrada"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor"
            )
    })
    @PostMapping
    public ResponseEntity<ApiResponse<TransferenciaResponse>> registrarTransferencia(
            @Parameter(description = "Datos de la transferencia a registrar", required = true)
            @Valid @RequestBody TransferenciaRequest request) {

        log.info("Registrando transferencia para empresa ID: {}", request.getEmpresaId());

        Transferencia transferencia = mapper.requestToDomain(request);
        Transferencia transferenciaRegistrada = transferenciaUseCase.registrarTransferencia(transferencia);
        TransferenciaResponse response = mapper.domainToResponse(transferenciaRegistrada);

        log.info("Transferencia registrada exitosamente con ID: {}", transferenciaRegistrada.getId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Transferencia registrada exitosamente", response));
    }

    @Operation(
            summary = "Obtener transferencias del ultimo mes",
            description = "Retorna todas las transferencias realizadas en los ultimos 30 dias"
    )
    @GetMapping("/ultimo-mes")
    public ResponseEntity<ApiResponse<List<TransferenciaResponse>>> getTransferenciasUltimoMes() {
        log.info("Obteniendo transferencias del ultimo mes");

        List<Transferencia> transferencias = transferenciaUseCase.getTransferenciasUltimoMes();
        List<TransferenciaResponse> response = mapper.domainListToResponseList(transferencias);

        log.info("Retornando {} transferencias del ultimo mes", response.size());
        return ResponseEntity.ok(ApiResponse.success(
                "Transferencias del ultimo mes obtenidas exitosamente",
                response
        ));
    }

    @Operation(
            summary = "Obtener transferencias por empresa",
            description = "Retorna todas las transferencias realizadas por una empresa especifica"
    )
    @GetMapping("/empresa/{empresaId}")
    public ResponseEntity<ApiResponse<List<TransferenciaResponse>>> getTransferenciasByEmpresa(
            @Parameter(description = "ID de la empresa", required = true, example = "1")
            @PathVariable Long empresaId) {

        log.info("Obteniendo transferencias por empresa para {}", empresaId);

        List<Transferencia> transferencias = transferenciaUseCase.getTransferenciasByEmpresa(empresaId);
        List<TransferenciaResponse> response = mapper.domainListToResponseList(transferencias);

        log.info("Retornando {} transferencias para empresa ID: {}", response.size(), empresaId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(
            summary = "Obtener transferencia por ID",
            description = "Retorna los datos de una transferencia especifica por su ID"
    )
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TransferenciaResponse>> getTransferenciaById(
            @Parameter(description = "ID de la transferencia", required = true, example = "1")
            @PathVariable Long id) {

        log.info("Obteniendo transferencia por ID: {}", id);

        Transferencia transferencia = transferenciaUseCase.findTransferenciaById(id);
        TransferenciaResponse response = mapper.domainToResponse(transferencia);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(
            summary = "Obtener todas las transferencias",
            description = "Retorna la lista completa de transferencias registradas"
    )
    @GetMapping
    public ResponseEntity<ApiResponse<List<TransferenciaResponse>>> getAllTransferencias() {
        log.info("Obteniendo todas las transferencias");

        List<Transferencia> transferencias = transferenciaUseCase.getAllTransferencias();
        List<TransferenciaResponse> response = mapper.domainListToResponseList(transferencias);

        log.info("Retornando {} transferencias", response.size());
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}