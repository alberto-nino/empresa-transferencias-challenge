package com.challenge.domain.model;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidad de dominio que representa una Empresa
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString
public class Empresa {

    private Long id;

    @NonNull
    private String cuit;

    @NonNull
    private String razonSocial;

    private LocalDateTime fechaAdhesion;

    private List<Transferencia> transferencias;

    /**
     * Valida que el CUIT tenga el formato correcto
     * @param cuit CUIT a validar
     * @return true si es valido
     */
    public static boolean isValidCuit(String cuit) {
        if (cuit == null || cuit.length() != 11) {
            return false;
        }
        return cuit.matches("\\d{11}");
    }

    /**
     * Verifica si la empresa se adhirió en el ultimo mes
     * @param days cantidad de días hacia atras a considerar
     * @return true si se adhirio en el periodo especificado
     */
    public boolean isAdhesionInLastDays(int days) {
        return fechaAdhesion != null &&
                fechaAdhesion.isAfter(LocalDateTime.now().minusDays(days));
    }

    /**
     * Verifica si la empresa realizo transferencias en el ultimo mes
     * @param days cantidad de dias hacia atras a considerar
     * @return true si realizo transferencias en el periodo especificado
     */
    public boolean hasTransferenciasInLastDays(int days) {
        if (transferencias == null || transferencias.isEmpty()) {
            return false;
        }

        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return transferencias.stream()
                .anyMatch(t -> t.getFechaTransferencia().isAfter(cutoffDate));
    }
}