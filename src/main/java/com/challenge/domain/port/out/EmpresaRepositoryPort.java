package com.challenge.domain.port.out;

import com.challenge.domain.model.Empresa;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de Empresas
 * Define las operaciones que debe implementar la infraestructura
 */
public interface EmpresaRepositoryPort {

    /**
     * Guarda una empresa
     * @param empresa la empresa a guardar
     * @return la empresa guardada
     */
    Empresa save(Empresa empresa);

    /**
     * Busca una empresa por ID
     * @param id el ID de la empresa
     * @return Optional con la empresa si existe
     */
    Optional<Empresa> findById(Long id);

    /**
     * Busca una empresa por CUIT
     * @param cuit el CUIT de la empresa
     * @return Optional con la empresa si existe
     */
    Optional<Empresa> findByCuit(String cuit);

    /**
     * Busca todas las empresas
     * @return lista de todas las empresas
     */
    List<Empresa> findAll();

    /**
     * Busca empresas que se adhirieron despues de una fecha
     * @param fecha fecha de corte
     * @return lista de empresas adheridas despues de la fecha
     */
    List<Empresa> findByFechaAdhesionAfter(LocalDateTime fecha);

    /**
     * Busca empresas que realizaron transferencias despues de una fecha
     * @param fecha fecha de corte
     * @return lista de empresas que realizaron transferencias despues de la fecha
     */
    List<Empresa> findEmpresasWithTransferenciasAfter(LocalDateTime fecha);

    /**
     * Verifica si existe una empresa con el CUIT dado
     * @param cuit el CUIT a verificar
     * @return true si existe la empresa
     */
    boolean existsByCuit(String cuit);

    /**
     * Elimina una empresa
     * @param id el ID de la empresa a eliminar
     */
    void deleteById(Long id);
}