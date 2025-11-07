package umg.edu.gt.logistica.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import umg.edu.gt.logistica.client.ComponenteAClient;
import umg.edu.gt.logistica.dto.PedidoResponseDTO;
import umg.edu.gt.logistica.models.Producto;
import umg.edu.gt.logistica.utils.CalculosLogistica;

import java.math.BigDecimal;
import java.util.List;

/**
 * Servicio que integra las funcionalidades del Componente C.
 * Implementa el flujo circular invocando al Componente A.
 * Cumple con Single Responsibility Principle.
 */
@Service
public class IntegracionService {
    
    private static final Logger logger = LoggerFactory.getLogger(IntegracionService.class);
    private final ComponenteAClient componenteAClient;
    
    public IntegracionService(ComponenteAClient componenteAClient) {
        this.componenteAClient = componenteAClient;
    }
    
    /**
     * Procesa un pedido: calcula el total de productos y valida contra el pedido del Componente A.
     * Este método completa el flujo circular de integración.
     * 
     * @param productos Lista de productos a procesar
     * @param pedidoId ID del pedido en el Componente A
     * @return BigDecimal con el total calculado
     */
    public BigDecimal procesarPedidoConValidacion(List<Producto> productos, Long pedidoId) {
        logger.info("Procesando pedido {} con {} productos", pedidoId, productos.size());
        
        // Calcular total usando utilidad del Componente C
        BigDecimal totalCalculado = CalculosLogistica.calcularTotal(productos);
        
        try {
            // Invocar al Componente A para validar (flujo circular)
            PedidoResponseDTO pedido = componenteAClient.obtenerPedido(pedidoId);
            logger.info("Pedido obtenido del Componente A: {}", pedido.getCodigo());
            
            // Comparar totales
            if (pedido.getTotal() != null && 
                pedido.getTotal().compareTo(totalCalculado) != 0) {
                logger.warn("Discrepancia en totales. Calculado: {}, Pedido: {}", 
                        totalCalculado, pedido.getTotal());
            }
        } catch (Exception e) {
            logger.error("Error al validar con Componente A: {}", e.getMessage());
        }
        
        return totalCalculado;
    }
}
