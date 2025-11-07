package umg.edu.gt.pedidos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO para respuesta de pedido.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponseDTO {

    private Long id;
    private String codigo;
    private Long clienteId;
    private String clienteNombre;
    private List<DetallePedidoDTO> detalles;
    private BigDecimal total;
    private String estado;
    private String observaciones;
    private String fechaCreacion;
}
