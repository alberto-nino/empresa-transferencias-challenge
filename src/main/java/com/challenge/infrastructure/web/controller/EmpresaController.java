package com.challenge.infrastructure.web.controller;

import com.challenge.domain.model.Empresa;
import com.challenge.domain.port.in.EmpresaUseCasePort;
import com.challenge.infrastructure.web.dto.request.EmpresaAdhesionRequest;
import com.challenge.infrastructure.web.dto.response.ApiResponse;
import com.challenge.infrastructure.web.dto.response.EmpresaResponse;
import com.challenge.infrastructure.web.mapper.EmpresaWebMapper;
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
import java.util.Collections;
import java.util.List;


@Slf4j
@RestController
@RequestMapping("/empresas")
@RequiredArgsConstructor
@Validated
@Tag(name = "Empresas", description = "Operaciones relacionadas con empresas")
public class EmpresaController {

    private final EmpresaUseCasePort empresaUseCase;
    private final EmpresaWebMapper mapper;

    @Operation(
            summary = "Obtener empresas con transferencias del ultimo mes",
            description = "Retorna todas las empresas que realizaron al menos una transferencia en los ultimos 30 dias"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Lista de empresas obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor"
            )
    })
    @GetMapping("/transferencias-ultimo-mes")
    public ResponseEntity<ApiResponse<List<EmpresaResponse>>> getEmpresasConTransferenciasUltimoMes() {
        log.info("Obteniendo empresas con transferencias del ultimo mes");

        List<Empresa> empresas = empresaUseCase.getEmpresasConTransferenciasUltimoMes();
        List<EmpresaResponse> response = mapper.domainListToResponseList(empresas);

        if (response == null) {
            response = Collections.emptyList();
        }

        log.info("Retornando {} empresas con transferencias del ultimo mes", response.size());
        return ResponseEntity.ok(ApiResponse.success(
                "Empresas con transferencias del ultimo mes obtenidas exitosamente",
                response
        ));
    }

    @Operation(
            summary = "Obtener empresas adheridas del ultimo mes",
            description = "Retorna todas las empresas que se adhirieron en los ultimos 30 dias"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Lista de empresas obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor"
            )
    })
    @GetMapping("/adheridas-ultimo-mes")
    public ResponseEntity<ApiResponse<List<EmpresaResponse>>> getEmpresasAdheridasUltimoMes() {
        log.info("Obteniendo empresas adheridas del ultimo mes");

        List<Empresa> empresas = empresaUseCase.getEmpresasAdheridasUltimoMes();
        List<EmpresaResponse> response = mapper.domainListToResponseList(empresas);

        if (response == null) {
            response = Collections.emptyList();
        }

        log.info("Retornando {} empresas adheridas del ultimo mes", response.size());
        return ResponseEntity.ok(ApiResponse.success(
                "Empresas adheridas del último mes obtenidas exitosamente",
                response
        ));
    }

    @Operation(
            summary = "Adherir nueva empresa",
            description = "Registra la adhesion de una nueva empresa al sistema"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Empresa adherida exitosamente",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Datos de entrada invalidos"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "Ya existe una empresa con el mismo CUIT"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor"
            )
    })
    @PostMapping("/adherir")
    public ResponseEntity<ApiResponse<EmpresaResponse>> adherirEmpresa(
            @Parameter(description = "Datos de la empresa a adherir", required = true)
            @Valid @RequestBody EmpresaAdhesionRequest request) {

        log.info("Adhiriendo empresa con CUIT: {}", request.getCuit());

        Empresa empresa = mapper.requestToDomain(request);
        Empresa empresaAdherida = empresaUseCase.adherirEmpresa(empresa);
        EmpresaResponse response = mapper.domainToResponse(empresaAdherida);

        log.info("Empresa adherida exitosamente con ID: {}", empresaAdherida.getId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Empresa adherida exitosamente", response));
    }

    @Operation(
            summary = "Obtener empresa por ID",
            description = "Retorna los datos de una empresa especifica por su ID"
    )
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmpresaResponse>> getEmpresaById(
            @Parameter(description = "ID de la empresa", required = true, example = "1")
            @PathVariable Long id) {

        log.info("Obteniendo empresa por ID {}", id);

        Empresa empresa = empresaUseCase.findEmpresaById(id);
        EmpresaResponse response = mapper.domainToResponse(empresa);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(
            summary = "Obtener todas las empresas",
            description = "Retorna la lista completa de empresas registradas"
    )
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmpresaResponse>>> getAllEmpresas() {
        log.info("Obteniendo todas las empresas");

        List<Empresa> empresas = empresaUseCase.getAllEmpresas();
        List<EmpresaResponse> response = mapper.domainListToResponseList(empresas);

        log.info("Retornando {} empresas", response.size());
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}