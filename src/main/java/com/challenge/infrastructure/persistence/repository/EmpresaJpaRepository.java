package com.challenge.infrastructure.persistence.repository;

import com.challenge.infrastructure.persistence.entity.EmpresaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmpresaJpaRepository extends JpaRepository<EmpresaEntity, Long> {

    /**
     * Busca una empresa por CUIT
     */
    Optional<EmpresaEntity> findByCuit(String cuit);

    /**
     * Verifica si existe una empresa con el CUIT dado
     */
    boolean existsByCuit(String cuit);

    /**
     * Busca empresas adheridas despues de una fecha
     */
    List<EmpresaEntity> findByFechaAdhesionAfter(LocalDateTime fecha);

    /**
     * Busca empresas que realizaron transferencias despues de una fecha
     */
    @Query("SELECT DISTINCT e FROM EmpresaEntity e " +
            "JOIN e.transferencias t " +
            "WHERE t.fechaTransferencia > :fecha")
    List<EmpresaEntity> findEmpresasWithTransferenciasAfter(@Param("fecha") LocalDateTime fecha);

    /**
     * Busca empresas por razon social (búsqueda parcial)
     */
    @Query("SELECT e FROM EmpresaEntity e " +
            "WHERE LOWER(e.razonSocial) LIKE LOWER(CONCAT('%', :razonSocial, '%'))")
    List<EmpresaEntity> findByRazonSocialContainingIgnoreCase(@Param("razonSocial") String razonSocial);
}