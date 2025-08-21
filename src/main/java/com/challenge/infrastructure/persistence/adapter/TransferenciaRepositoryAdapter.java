package com.challenge.infrastructure.persistence.adapter;

import com.challenge.domain.model.Transferencia;
import com.challenge.domain.port.out.TransferenciaRepositoryPort;
import com.challenge.infrastructure.persistence.entity.TransferenciaEntity;
import com.challenge.infrastructure.persistence.mapper.TransferenciaEntityMapper;
import com.challenge.infrastructure.persistence.repository.TransferenciaJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador que implementa el puerto de salida para persistencia de Transferencias
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TransferenciaRepositoryAdapter implements TransferenciaRepositoryPort {

    private final TransferenciaJpaRepository jpaRepository;
    private final TransferenciaEntityMapper mapper;

    @Override
    public Transferencia save(Transferencia transferencia) {
        log.debug("Guardando transferencia para empresa ID: {}", transferencia.getEmpresaId());

        TransferenciaEntity entity = mapper.toEntity(transferencia);
        TransferenciaEntity savedEntity = jpaRepository.save(entity);

        log.debug("Transferencia guardada con ID: {}", savedEntity.getId());
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Transferencia> findById(Long id) {
        log.debug("Buscando transferencia por ID: {}", id);
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Transferencia> findAll() {
        log.debug("Obteniendo todas las transferencias");
        List<TransferenciaEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    @Override
    public List<Transferencia> findByEmpresaId(Long empresaId) {
        log.debug("Buscando transferencias para empresa ID: {}", empresaId);
        List<TransferenciaEntity> entities = jpaRepository.findByEmpresaId(empresaId);
        return mapper.toDomainList(entities);
    }

    @Override
    public List<Transferencia> findByFechaTransferenciaAfter(LocalDateTime fecha) {
        log.debug("Buscando transferencias despues de: {}", fecha);
        List<TransferenciaEntity> entities = jpaRepository.findByFechaTransferenciaAfter(fecha);
        return mapper.toDomainList(entities);
    }

    @Override
    public List<Transferencia> findByEmpresaIdAndFechaTransferenciaAfter(Long empresaId, LocalDateTime fecha) {
        log.debug("Buscando transferencias para empresa ID: {} despues de: {}", empresaId, fecha);
        List<TransferenciaEntity> entities = jpaRepository.findByEmpresaIdAndFechaTransferenciaAfter(empresaId, fecha);
        return mapper.toDomainList(entities);
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Eliminando transferencia con ID: {}", id);
        jpaRepository.deleteById(id);
    }
}