package umg.edu.gt.logistica.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para respuesta de pedido desde el Componente A.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponseDTO {
    private Long id;
    private String codigo;
    private Long clienteId;
    private BigDecimal total;
    private String estado;
    private String fechaCreacion;
}
