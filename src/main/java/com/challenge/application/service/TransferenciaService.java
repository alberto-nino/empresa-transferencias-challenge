package com.challenge.application.service;

import com.challenge.domain.exception.DomainException;
import com.challenge.domain.exception.EmpresaNotFoundException;
import com.challenge.domain.model.Transferencia;
import com.challenge.domain.port.in.EmpresaUseCasePort;
import com.challenge.domain.port.in.TransferenciaUseCasePort;
import com.challenge.domain.port.out.TransferenciaRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Servicio de aplicacion que implementa los casos de uso para Transferencias
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class TransferenciaService implements TransferenciaUseCasePort {

    private final TransferenciaRepositoryPort transferenciaRepository;
    private final EmpresaUseCasePort empresaUseCase;

    @Value("${challenge.business.last-month-days:30}")
    private int lastMonthDays;

    @Override
    public Transferencia registrarTransferencia(Transferencia transferencia) {
        log.info("Registrando nueva transferencia para empresa ID: {}", transferencia.getEmpresaId());
        log.info("Antes de validaaaar");
        validateTransferenciaForRegistration(transferencia);
        log.info("Pasooo por aquiiiiii no hay error");
        empresaUseCase.findEmpresaById(transferencia.getEmpresaId());
        transferencia.setFechaTransferencia(LocalDateTime.now());

        Transferencia transferenciaGuardada = transferenciaRepository.save(transferencia);
        log.info("Transferencia registrada exitosamente con ID: {}", transferenciaGuardada.getId());

        return transferenciaGuardada;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transferencia> getTransferenciasUltimoMes() {
        log.info("Buscando transferencias de los ultimos {} dias", lastMonthDays);

        LocalDateTime fechaCorte = LocalDateTime.now().minusDays(lastMonthDays);
        List<Transferencia> transferencias = transferenciaRepository.findByFechaTransferenciaAfter(fechaCorte);

        log.info("Encontradas {} transferencias en el ultimo mes", transferencias.size());
        return transferencias;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transferencia> getTransferenciasByEmpresa(Long empresaId) {
        log.debug("Buscando transferencias para empresa ID: {}", empresaId);
        empresaUseCase.findEmpresaById(empresaId);
        return transferenciaRepository.findByEmpresaId(empresaId);
    }

    @Override
    @Transactional(readOnly = true)
    public Transferencia findTransferenciaById(Long id) {
        log.debug("Buscando transferencia por ID: {}", id);
        return transferenciaRepository.findById(id)
                .orElseThrow(() -> new DomainException("Transferencia no encontrada con ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Transferencia> getAllTransferencias() {
        log.debug("Obteniendo todas las transferencias");
        return transferenciaRepository.findAll();
    }

    /**
     * Valida los datos de una transferencia para registro
     */
    private void validateTransferenciaForRegistration(Transferencia transferencia) {
        if (transferencia == null) {
            throw new DomainException("Los datos de la transferencia son requeridos");
        }
        if (transferencia.getEmpresaId() == null) {
            throw new DomainException("El ID de la empresa es requerido");
        }
        if (transferencia.getImporte() == null) {
            throw new DomainException("El importe es requerido");
        }
        if (!transferencia.isImporteValido()) {
            throw new DomainException("El importe debe ser mayor a cero");
        }
        if (transferencia.getCuentaDebito() == null || transferencia.getCuentaDebito().trim().isEmpty()) {
            throw new DomainException("La cuenta debito es requerida");
        }
        if (transferencia.getCuentaCredito() == null || transferencia.getCuentaCredito().trim().isEmpty()) {
            throw new DomainException("La cuenta credito es requerida");
        }
        if (!transferencia.sonCuentasDiferentes()) {
            throw new DomainException("Las cuentas debito y credito deben ser diferentes");
        }
        if (transferencia.getCuentaDebito().length() < 10) {
            throw new DomainException("La cuenta debito debe tener al menos 10 caracteres");
        }
        if (transferencia.getCuentaCredito().length() < 10) {
            throw new DomainException("La cuenta credito debe tener al menos 10 caracteres");
        }
    }
}