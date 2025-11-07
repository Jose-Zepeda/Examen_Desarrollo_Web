package umg.edu.gt.logistica.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Modelo que representa un producto en el sistema logístico.
 * Cumple con el principio de Single Responsibility (SOLID) - solo maneja datos del producto.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    
    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer cantidad;
    private String categoria;
    
    /**
     * Calcula el subtotal de este producto (precio * cantidad).
     * 
     * @return BigDecimal con el subtotal calculado
     */
    public BigDecimal calcularSubtotal() {
        if (precio == null || cantidad == null) {
            return BigDecimal.ZERO;
        }
        return precio.multiply(BigDecimal.valueOf(cantidad));
    }
}
