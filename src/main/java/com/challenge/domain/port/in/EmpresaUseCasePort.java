package com.challenge.domain.port.in;

import com.challenge.domain.model.Empresa;
import java.util.List;

/**
 * Puerto de entrada para casos de uso relacionados con Empresas
 */
public interface EmpresaUseCasePort {

    /**
     * Obtiene empresas que realizaron transferencias en el ultimo mes
     * @return lista de empresas List<Empresa>
     */
    List<Empresa> getEmpresasConTransferenciasUltimoMes();

    /**
     * Obtiene empresas que se adhirieron en el ultimo mes
     * @return lista de empresas List<Empresa>
     */
    List<Empresa> getEmpresasAdheridasUltimoMes();

    /**
     * Realiza la adhesion de una nueva empresa
     * @param empresa datos de la empresa a adherir
     * @return la empresa adherida Empresa
     */
    Empresa adherirEmpresa(Empresa empresa);

    /**
     * Busca una empresa por ID
     * @param id ID de la empresa
     * @return la empresa encontrada Empresa
     */
    Empresa findEmpresaById(Long id);

    /**
     * Busca una empresa por CUIT
     * @param cuit CUIT de la empresa
     * @return la empresa encontrada Empresa
     */
    Empresa findEmpresaByCuit(String cuit);

    /**
     * Lista todas las empresas
     * @return lista de todas las empresas List<Empresa>
     */
    List<Empresa> getAllEmpresas();
}