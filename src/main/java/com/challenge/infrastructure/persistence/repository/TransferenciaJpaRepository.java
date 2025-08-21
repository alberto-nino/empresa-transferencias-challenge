package com.challenge.infrastructure.persistence.repository;

import com.challenge.infrastructure.persistence.entity.TransferenciaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransferenciaJpaRepository extends JpaRepository<TransferenciaEntity, Long> {

    /**
     * Busca transferencias por empresa
     */
    List<TransferenciaEntity> findByEmpresaId(Long empresaId);

    /**
     * Busca transferencias realizadas despues de una fecha
     */
    List<TransferenciaEntity> findByFechaTransferenciaAfter(LocalDateTime fecha);

    /**
     * Busca transferencias de una empresa realizadas despues de una fecha
     */
    List<TransferenciaEntity> findByEmpresaIdAndFechaTransferenciaAfter(Long empresaId, LocalDateTime fecha);

    /**
     * Obtiene el total transferido por una empresa
     */
    @Query("SELECT COALESCE(SUM(t.importe), 0) FROM TransferenciaEntity t WHERE t.empresaId = :empresaId")
    BigDecimal getTotalTransferidoPorEmpresa(@Param("empresaId") Long empresaId);

    /**
     * Busca transferencias por rango de importes
     */
    List<TransferenciaEntity> findByImporteBetween(BigDecimal importeMinimo, BigDecimal importeMaximo);

    /**
     * Cuenta transferencias por empresa en un periodo
     */
    @Query("SELECT COUNT(t) FROM TransferenciaEntity t " +
            "WHERE t.empresaId = :empresaId " +
            "AND t.fechaTransferencia BETWEEN :fechaInicio AND :fechaFin")
    Long countTransferenciasByEmpresaAndPeriodo(
            @Param("empresaId") Long empresaId,
            @Param("fechaInicio") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin
    );
}