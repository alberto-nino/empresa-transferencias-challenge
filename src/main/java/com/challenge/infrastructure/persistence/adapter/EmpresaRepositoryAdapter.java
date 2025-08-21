package com.challenge.infrastructure.persistence.adapter;

import com.challenge.domain.model.Empresa;
import com.challenge.domain.port.out.EmpresaRepositoryPort;
import com.challenge.infrastructure.persistence.entity.EmpresaEntity;
import com.challenge.infrastructure.persistence.mapper.EmpresaEntityMapper;
import com.challenge.infrastructure.persistence.repository.EmpresaJpaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador que implementa el puerto de salida para persistencia de Empresas
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EmpresaRepositoryAdapter implements EmpresaRepositoryPort {

    private final EmpresaJpaRepository jpaRepository;
    private final EmpresaEntityMapper mapper;

    @Override
    public Empresa save(Empresa empresa) {
        log.debug("Guardando empresa con CUIT: {}", empresa.getCuit());
        EmpresaEntity entity = mapper.toEntity(empresa);
        EmpresaEntity savedEntity = jpaRepository.save(entity);

        log.debug("Empresa guardada con ID: {}", savedEntity.getId());
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Empresa> findById(Long id) {
        log.debug("Buscando empresa por ID: {}", id);
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Empresa> findByCuit(String cuit) {
        log.debug("Buscando empresa por CUIT: {}", cuit);
        return jpaRepository.findByCuit(cuit)
                .map(mapper::toDomain);
    }

    @Override
    public List<Empresa> findAll() {
        log.debug("Obteniendo todas las empresas");
        List<EmpresaEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    @Override
    public List<Empresa> findByFechaAdhesionAfter(LocalDateTime fecha) {
        log.debug("Buscando empresas adheridas despues de: {}", fecha);
        List<EmpresaEntity> entities = jpaRepository.findByFechaAdhesionAfter(fecha);
        return mapper.toDomainList(entities);
    }

    @Override
    public List<Empresa> findEmpresasWithTransferenciasAfter(LocalDateTime fecha) {
        log.debug("Buscando empresas con transferencias despues de: {}", fecha);
        List<EmpresaEntity> entities = jpaRepository.findEmpresasWithTransferenciasAfter(fecha);
        return mapper.toDomainList(entities);
    }

    @Override
    public boolean existsByCuit(String cuit) {
        log.debug("Verificando si existe empresa con CUIT: {}", cuit);
        return jpaRepository.existsByCuit(cuit);
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Eliminando empresa con ID: {}", id);
        jpaRepository.deleteById(id);
    }
}