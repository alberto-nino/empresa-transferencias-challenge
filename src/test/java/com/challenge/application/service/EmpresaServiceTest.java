package com.challenge.application.service;

import com.challenge.domain.exception.DomainException;
import com.challenge.domain.exception.EmpresaNotFoundException;
import com.challenge.domain.model.Empresa;
import com.challenge.domain.port.out.EmpresaRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para EmpresaService
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("EmpresaService Tests")
class EmpresaServiceTest {

    @Mock
    private EmpresaRepositoryPort empresaRepository;

    @InjectMocks
    private EmpresaService empresaService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(empresaService, "lastMonthDays", 30);
    }

    @Test
    @DisplayName("Debe adherir empresa exitosamente")
    void debeAdherirEmpresaExitosamente() {
        // Given
        Empresa empresa = Empresa.builder()
                .cuit("20123456789")
                .razonSocial("Empresa Test S.A.")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        Empresa empresaGuardada = Empresa.builder()
                .id(1L)
                .cuit("20123456789")
                .razonSocial("Empresa Test S.A.")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        when(empresaRepository.existsByCuit(anyString())).thenReturn(false);
        when(empresaRepository.save(any(Empresa.class))).thenReturn(empresaGuardada);

        // When
        Empresa resultado = empresaService.adherirEmpresa(empresa);

        // Then
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getCuit()).isEqualTo("20123456789");
        assertThat(resultado.getFechaAdhesion()).isNotNull();

        verify(empresaRepository).existsByCuit("20123456789");
        verify(empresaRepository).save(any(Empresa.class));
    }

    @Test
    @DisplayName("Debe fallar al adherir empresa con CUIT duplicado")
    void debeFallarAlAdherirEmpresaConCuitDuplicado() {
        // Given
        Empresa empresa = Empresa.builder()
                .cuit("20123456789")
                .razonSocial("Empresa Test S.A.")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        when(empresaRepository.existsByCuit(anyString())).thenReturn(true);

        // When & Then
        assertThatThrownBy(() -> empresaService.adherirEmpresa(empresa))
                .isInstanceOf(DomainException.class)
                .hasMessage("Ya existe una empresa con CUIT: 20123456789");

        verify(empresaRepository).existsByCuit("20123456789");
        verify(empresaRepository, never()).save(any(Empresa.class));
    }

    @Test
    @DisplayName("Debe fallar al adherir empresa con CUIT inválido")
    void debeFallarAlAdherirEmpresaConCuitInvalido() {
        // Given
        Empresa empresa = Empresa.builder()
                .cuit("123") // CUIT inválido
                .razonSocial("Empresa Test S.A.")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        // When & Then
        assertThatThrownBy(() -> empresaService.adherirEmpresa(empresa))
                .isInstanceOf(DomainException.class)
                .hasMessage("El CUIT debe tener 11 dígitos numéricos");

        verify(empresaRepository, never()).existsByCuit(anyString());
        verify(empresaRepository, never()).save(any(Empresa.class));
    }

    @Test
    @DisplayName("Debe obtener empresas adheridas del último mes")
    void debeObtenerEmpresasAdheridasUltimoMes() {
        // Given
        List<Empresa> empresasEsperadas = Arrays.asList(
                Empresa.builder().id(1L).cuit("20123456789").razonSocial("Empresa 1").fechaAdhesion(LocalDateTime.now()).build(),
                Empresa.builder().id(2L).cuit("30987654321").razonSocial("Empresa 2").fechaAdhesion(LocalDateTime.now()).build()
        );

        when(empresaRepository.findByFechaAdhesionAfter(any(LocalDateTime.class)))
                .thenReturn(empresasEsperadas);

        // When
        List<Empresa> resultado = empresaService.getEmpresasAdheridasUltimoMes();

        // Then
        assertThat(resultado).hasSize(2);
        assertThat(resultado).containsExactlyElementsOf(empresasEsperadas);

        verify(empresaRepository).findByFechaAdhesionAfter(any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Debe obtener empresas con transferencias del último mes")
    void debeObtenerEmpresasConTransferenciasUltimoMes() {
        // Given
        List<Empresa> empresasEsperadas = Arrays.asList(
                Empresa.builder().id(1L).cuit("20123456789").razonSocial("Empresa 1").fechaAdhesion(LocalDateTime.now()).build()
        );

        when(empresaRepository.findEmpresasWithTransferenciasAfter(any(LocalDateTime.class)))
                .thenReturn(empresasEsperadas);

        // When
        List<Empresa> resultado = empresaService.getEmpresasConTransferenciasUltimoMes();

        // Then
        assertThat(resultado).hasSize(1);
        assertThat(resultado).containsExactlyElementsOf(empresasEsperadas);

        verify(empresaRepository).findEmpresasWithTransferenciasAfter(any(LocalDateTime.class));
    }

    @Test
    @DisplayName("Debe encontrar empresa por ID")
    void debeEncontrarEmpresaPorId() {
        // Given
        Long empresaId = 1L;
        Empresa empresaEsperada = Empresa.builder()
                .id(empresaId)
                .cuit("20123456789")
                .razonSocial("Empresa Test")
                .fechaAdhesion(LocalDateTime.now())
                .build();

        when(empresaRepository.findById(empresaId)).thenReturn(Optional.of(empresaEsperada));

        // When
        Empresa resultado = empresaService.findEmpresaById(empresaId);

        // Then
        assertThat(resultado).isEqualTo(empresaEsperada);
        verify(empresaRepository).findById(empresaId);
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando empresa no existe por ID")
    void debeLanzarExcepcionCuandoEmpresaNoExistePorId() {
        // Given
        Long empresaId = 999L;
        when(empresaRepository.findById(empresaId)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> empresaService.findEmpresaById(empresaId))
                .isInstanceOf(EmpresaNotFoundException.class)
                .hasMessage("Empresa no encontrada con ID: 999");

        verify(empresaRepository).findById(empresaId);
    }
}