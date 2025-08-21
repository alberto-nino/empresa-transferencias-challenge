package com.challenge.domain.port.in;

import com.challenge.domain.model.Transferencia;
import java.util.List;

/**
 * Puerto de entrada para casos de uso relacionados con Transferencias
 */
public interface TransferenciaUseCasePort {

    /**
     * Registra una nueva transferencia
     * @param transferencia datos de la transferencia
     * @return la transferencia registrada Transferencia
     */
    Transferencia registrarTransferencia(Transferencia transferencia);

    /**
     * Obtiene transferencias del ultimo mes
     * @return lista de transferencias List<Transferencia>
     */
    List<Transferencia> getTransferenciasUltimoMes();

    /**
     * Obtiene transferencias por empresa
     * @param empresaId ID de la empresa
     * @return lista de transferencias List<Transferencia>
     */
    List<Transferencia> getTransferenciasByEmpresa(Long empresaId);

    /**
     * Busca una transferencia por ID
     * @param id ID de la transferencia
     * @return la transferencia encontrada Transferencia
     */
    Transferencia findTransferenciaById(Long id);

    /**
     * Lista todas las transferencias
     * @return lista de todas las transferencias List<Transferencia>
     */
    List<Transferencia> getAllTransferencias();
}