package com.challenge.application.service;

import com.challenge.domain.exception.DomainException;
import com.challenge.domain.exception.EmpresaNotFoundException;
import com.challenge.domain.model.Empresa;
import com.challenge.domain.port.in.EmpresaUseCasePort;
import com.challenge.domain.port.out.EmpresaRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Servicio de aplicacion que implementa los casos de uso para Empresas
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EmpresaService implements EmpresaUseCasePort {

    private final EmpresaRepositoryPort empresaRepository;

    @Value("${challenge.business.last-month-days:30}")
    private int lastMonthDays;

    @Override
    @Transactional(readOnly = true)
    public List<Empresa> getEmpresasConTransferenciasUltimoMes() {
        log.info("Buscando empresas con transferencias en los ultimos {} dias", lastMonthDays);

        LocalDateTime fechaCorte = LocalDateTime.now().minusDays(lastMonthDays);
        List<Empresa> empresas = empresaRepository.findEmpresasWithTransferenciasAfter(fechaCorte);

        log.info("Encontradas {} empresas con transferencias en el ultimo mes", empresas.size());
        return empresas;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empresa> getEmpresasAdheridasUltimoMes() {
        log.info("Buscando empresas adheridas en los ultimos {} dias", lastMonthDays);

        LocalDateTime fechaCorte = LocalDateTime.now().minusDays(lastMonthDays);
        List<Empresa> empresas = empresaRepository.findByFechaAdhesionAfter(fechaCorte);

        log.info("Encontradas {} empresas adheridas en el ultimo mes", empresas.size());
        return empresas;
    }

    @Override
    public Empresa adherirEmpresa(Empresa empresa) {
        log.info("Iniciando adhesion de empresa con CUIT: {}", empresa.getCuit());

        validateEmpresaForAdhesion(empresa);

        if (empresaRepository.existsByCuit(empresa.getCuit())) {
            throw new DomainException("Ya existe una empresa con CUIT: " + empresa.getCuit());
        }

        empresa.setFechaAdhesion(LocalDateTime.now());

        Empresa empresaGuardada = empresaRepository.save(empresa);
        log.info("Empresa adherida exitosamente con ID: {} y CUIT: {}",
                empresaGuardada.getId(), empresaGuardada.getCuit());

        return empresaGuardada;
    }

    @Override
    @Transactional(readOnly = true)
    public Empresa findEmpresaById(Long id) {
        log.debug("Buscando empresa por ID: {}", id);

        return empresaRepository.findById(id)
                .orElseThrow(() -> new EmpresaNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Empresa findEmpresaByCuit(String cuit) {
        log.debug("Buscando empresa por CUIT: {}", cuit);

        return empresaRepository.findByCuit(cuit)
                .orElseThrow(() -> new EmpresaNotFoundException(cuit, true));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Empresa> getAllEmpresas() {
        log.debug("Obteniendo todas las empresas");

        return empresaRepository.findAll();
    }

    /**
     * Valida los datos de una empresa para adhesion
     */
    private void validateEmpresaForAdhesion(Empresa empresa) {
        if (empresa == null) {
            throw new DomainException("Los datos de la empresa son requeridos");
        }

        if (empresa.getCuit() == null || empresa.getCuit().trim().isEmpty()) {
            throw new DomainException("El CUIT es requerido");
        }

        if (!Empresa.isValidCuit(empresa.getCuit())) {
            throw new DomainException("El CUIT debe tener 11 digitos numericos");
        }

        if (empresa.getRazonSocial() == null || empresa.getRazonSocial().trim().isEmpty()) {
            throw new DomainException("La razon social es requerida");
        }

        if (empresa.getRazonSocial().length() > 255) {
            throw new DomainException("La razon social no puede exceder 255 caracteres");
        }
    }
}