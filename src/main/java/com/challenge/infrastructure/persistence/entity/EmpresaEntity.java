package com.challenge.infrastructure.persistence.entity;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "empresas", indexes = {
        @Index(name = "idx_empresa_cuit", columnList = "cuit", unique = true),
        @Index(name = "idx_empresa_fecha_adhesion", columnList = "fecha_adhesion")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = "transferencias")
public class EmpresaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El CUIT es requerido")
    @Pattern(regexp = "\\d{11}", message = "El CUIT debe tener 11 digitos")
    @Column(name = "cuit", nullable = false, unique = true, length = 11)
    private String cuit;

    @NotBlank(message = "La razon social es requerida")
    @Size(max = 255, message = "La razon social no puede exceder 255 caracteres")
    @Column(name = "razon_social", nullable = false)
    private String razonSocial;

    @NotNull(message = "La fecha de adhesion es requerida")
    @Column(name = "fecha_adhesion", nullable = false)
    private LocalDateTime fechaAdhesion;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "empresa", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<TransferenciaEntity> transferencias;
}