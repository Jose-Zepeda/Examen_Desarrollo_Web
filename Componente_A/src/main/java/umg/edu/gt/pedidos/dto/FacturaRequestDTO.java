package umg.edu.gt.pedidos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO para crear factura en Componente B.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacturaRequestDTO {
    private Long proveedorId;
    private String numeroFactura;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private BigDecimal subtotal;
    private BigDecimal impuestos;
    private BigDecimal descuentos;
    private String descripcion;
}
