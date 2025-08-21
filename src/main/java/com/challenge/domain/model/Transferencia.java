package com.challenge.domain.model;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad de dominio que representa una Transferencia
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class Transferencia {

    private Long id;

    @NonNull
    private BigDecimal importe;

    @NonNull
    private Long empresaId;

    @NonNull
    private String cuentaDebito;

    @NonNull
    private String cuentaCredito;

    private LocalDateTime fechaTransferencia;

    private Empresa empresa;

    /**
     * Valida que el importe sea positivo
     * @return true si el importe es valido
     */
    public boolean isImporteValido() {
        return importe != null && importe.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Valida que las cuentas no sean iguales
     * @return true si las cuentas son diferentes
     */
    public boolean sonCuentasDiferentes() {
        return cuentaDebito != null && cuentaCredito != null &&
                !cuentaDebito.equals(cuentaCredito);
    }

    /**
     * Verifica si la transferencia fue realizada en el ultimo mes
     * @param days cantidad de dias hacia atras a considerar
     * @return true si fue realizada en el período especificado
     */
    public boolean isTransferenciaInLastDays(int days) {
        return fechaTransferencia != null &&
                fechaTransferencia.isAfter(LocalDateTime.now().minusDays(days));
    }
}