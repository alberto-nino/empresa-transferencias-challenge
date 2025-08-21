package com.challenge.domain.port.out;

import com.challenge.domain.model.Transferencia;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de Transferencias
 */
public interface TransferenciaRepositoryPort {

    /**
     * Guarda una transferencia
     * @param transferencia la transferencia a guardar
     * @return la transferencia guardada
     */
    Transferencia save(Transferencia transferencia);

    /**
     * Busca una transferencia por ID
     * @param id el ID de la transferencia
     * @return Optional con la transferencia si existe
     */
    Optional<Transferencia> findById(Long id);

    /**
     * Busca todas las transferencias
     * @return lista de todas las transferencias
     */
    List<Transferencia> findAll();

    /**
     * Busca transferencias por empresa
     * @param empresaId ID de la empresa
     * @return lista de transferencias de la empresa
     */
    List<Transferencia> findByEmpresaId(Long empresaId);

    /**
     * Busca transferencias realizadas despues de una fecha
     * @param fecha fecha de corte
     * @return lista de transferencias realizadas despues de la fecha
     */
    List<Transferencia> findByFechaTransferenciaAfter(LocalDateTime fecha);

    /**
     * Busca transferencias de una empresa realizadas despues de una fecha
     * @param empresaId ID de la empresa
     * @param fecha fecha de corte
     * @return lista de transferencias
     */
    List<Transferencia> findByEmpresaIdAndFechaTransferenciaAfter(Long empresaId, LocalDateTime fecha);

    /**
     * Elimina una transferencia
     * @param id el ID de la transferencia a eliminar
     */
    void deleteById(Long id);
}