package com.challenge.infrastructure.web.controller;

import com.challenge.domain.model.Empresa;
import com.challenge.domain.port.in.EmpresaUseCasePort;
import com.challenge.infrastructure.web.dto.request.EmpresaAdhesionRequest;
import com.challenge.infrastructure.web.mapper.EmpresaWebMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests de integración para EmpresaController
 */
@WebMvcTest(EmpresaController.class)
@DisplayName("EmpresaController Integration Tests")
class EmpresaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EmpresaUseCasePort empresaUseCase;

    @MockBean
    private EmpresaWebMapper mapper;

    @Test
    @DisplayName("POST /empresas/adherir - Debe adherir empresa exitosamente")
    void debeAdherirEmpresaExitosamente() throws Exception {
        // Given
        EmpresaAdhesionRequest request = EmpresaAdhesionRequest.builder()
                .cuit("20123456789")
                .razonSocial("Empresa Test S.A.")
                .build();

        Empresa empresaDominio = Empresa.builder()
                .cuit("20123456789")
                .razonSocial("Empresa Test S.A.")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        Empresa empresaAdherida = Empresa.builder()
                .id(1L)
                .cuit("20123456789")
                .razonSocial("Empresa Test S.A.")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        when(mapper.requestToDomain(any())).thenReturn(empresaDominio);
        when(empresaUseCase.adherirEmpresa(any())).thenReturn(empresaAdherida);
        when(mapper.domainToResponse(any())).thenReturn(null); // Simplificado para el test

        // When & Then
        mockMvc.perform(post("/empresas/adherir")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Empresa adherida exitosamente"));
    }

    @Test
    @DisplayName("POST /empresas/adherir - Debe fallar con CUIT inválido")
    void debeFallarConCuitInvalido() throws Exception {
        // Given
        EmpresaAdhesionRequest request = EmpresaAdhesionRequest.builder()
                .cuit("123") // CUIT inválido
                .razonSocial("Empresa Test S.A.")
                .build();

        // When & Then
        mockMvc.perform(post("/empresas/adherir")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /empresas/adheridas-ultimo-mes - Debe retornar empresas adheridas")
    void debeRetornarEmpresasAdheridas() throws Exception {
        // Given
        List<Empresa> empresas = Arrays.asList(
                Empresa.builder().id(1L).cuit("20123456789").razonSocial("Empresa 1").fechaAdhesion(LocalDateTime.now()).build(),
                Empresa.builder().id(2L).cuit("30987654321").razonSocial("Empresa 2").fechaAdhesion(LocalDateTime.now()).build()
        );

        when(empresaUseCase.getEmpresasAdheridasUltimoMes()).thenReturn(empresas);
        when(mapper.domainListToResponseList(any())).thenReturn(null); // Simplificado para el test

        // When & Then
        mockMvc.perform(get("/empresas/adheridas-ultimo-mes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    @DisplayName("GET /empresas/con-transferencias-ultimo-mes - Debe retornar empresas con transferencias")
    void debeRetornarEmpresasConTransferencias() throws Exception {
        // Given
        List<Empresa> empresas = Arrays.asList(
                Empresa.builder().id(1L).cuit("20123456789").razonSocial("Empresa 1").fechaAdhesion(LocalDateTime.now()).build()
        );

        when(empresaUseCase.getEmpresasConTransferenciasUltimoMes()).thenReturn(empresas);
        when(mapper.domainListToResponseList(any())).thenReturn(null); // Simplificado para el test

        // When & Then
        mockMvc.perform(get("/empresas/con-transferencias-ultimo-mes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}