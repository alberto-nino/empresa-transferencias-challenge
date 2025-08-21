package com.challenge.infrastructure.persistence.entity;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transferencias", indexes = {
        @Index(name = "idx_transferencia_empresa", columnList = "empresa_id"),
        @Index(name = "idx_transferencia_fecha", columnList = "fecha_transferencia"),
        @Index(name = "idx_transferencia_empresa_fecha", columnList = "empresa_id, fecha_transferencia")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = "empresa")
public class TransferenciaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El importe es requerido")
    @DecimalMin(value = "0.01", message = "El importe debe ser mayor a cero")
    @Column(name = "importe", nullable = false, precision = 15, scale = 2)
    private BigDecimal importe;

    @NotNull(message = "El ID de empresa es requerido")
    @Column(name = "empresa_id", nullable = false)
    private Long empresaId;

    @NotBlank(message = "La cuenta debito es requerida")
    @Size(min = 10, max = 50, message = "La cuenta debito debe tener entre 10 y 50 caracteres")
    @Column(name = "cuenta_debito", nullable = false, length = 50)
    private String cuentaDebito;

    @NotBlank(message = "La cuenta credito es requerida")
    @Size(min = 10, max = 50, message = "La cuenta credito debe tener entre 10 y 50 caracteres")
    @Column(name = "cuenta_credito", nullable = false, length = 50)
    private String cuentaCredito;

    @NotNull(message = "La fecha de transferencia es requerida")
    @Column(name = "fecha_transferencia", nullable = false)
    private LocalDateTime fechaTransferencia;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", insertable = false, updatable = false)
    private EmpresaEntity empresa;
}
