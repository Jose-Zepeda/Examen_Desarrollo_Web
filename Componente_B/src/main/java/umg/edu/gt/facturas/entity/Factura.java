package umg.edu.gt.facturas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad Factura - Representa una factura en el sistema.
 * Principio Single Responsibility: Solo maneja datos de facturas.
 */
@Entity
@Table(name = "facturas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigoUnico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    private Proveedor proveedor;

    @NotBlank(message = "El número de factura es obligatorio")
    @Column(nullable = false, unique = true, length = 50)
    private String numeroFactura;

    @NotNull(message = "La fecha de emisión es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaEmision;

    @NotNull(message = "La fecha de vencimiento es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaVencimiento;

    @NotNull(message = "El subtotal es obligatorio")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    @NotNull(message = "Los impuestos son obligatorios")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal impuestos;

    @NotNull(message = "Los descuentos son obligatorios")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal descuentos;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private EstadoFactura estado = EstadoFactura.PENDIENTE;

    @Column(length = 500)
    private String descripcion;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    public enum EstadoFactura {
        PENDIENTE,
        PAGADA,
        VENCIDA,
        CANCELADA
    }

    @PrePersist
    protected void onCreate() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
        calcularTotal();
    }

    @PreUpdate
    protected void onUpdate() {
        calcularTotal();
    }

    private void calcularTotal() {
        if (subtotal != null && impuestos != null && descuentos != null) {
            total = subtotal.add(impuestos).subtract(descuentos);
        }
    }
}
