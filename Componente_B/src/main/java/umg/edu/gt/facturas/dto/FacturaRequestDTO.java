package umg.edu.gt.facturas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO para solicitud de creación de Factura.
 * Principio Single Responsibility: Solo transferencia de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacturaRequestDTO {

    @NotNull(message = "El ID del proveedor es obligatorio")
    private Long proveedorId;

    @NotBlank(message = "El número de factura es obligatorio")
    private String numeroFactura;

    @NotNull(message = "La fecha de emisión es obligatoria")
    private LocalDate fechaEmision;

    @NotNull(message = "La fecha de vencimiento es obligatoria")
    private LocalDate fechaVencimiento;

    @NotNull(message = "El subtotal es obligatorio")
    private BigDecimal subtotal;

    @NotNull(message = "Los impuestos son obligatorios")
    private BigDecimal impuestos;

    @NotNull(message = "Los descuentos son obligatorios")
    private BigDecimal descuentos;

    private String descripcion;
}
