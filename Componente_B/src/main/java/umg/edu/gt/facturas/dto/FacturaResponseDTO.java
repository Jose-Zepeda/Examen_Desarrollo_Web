package umg.edu.gt.facturas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import umg.edu.gt.facturas.entity.Factura;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO para respuesta de Factura.
 * Principio Single Responsibility: Solo transferencia de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacturaResponseDTO {

    private Long id;
    private String codigoUnico;
    private Long proveedorId;
    private ProveedorResponseDTO proveedor;
    private String numeroFactura;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private BigDecimal subtotal;
    private BigDecimal impuestos;
    private BigDecimal descuentos;
    private BigDecimal total;
    private Factura.EstadoFactura estado;
    private String descripcion;
    private LocalDateTime fechaRegistro;
}
