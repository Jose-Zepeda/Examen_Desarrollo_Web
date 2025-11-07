package umg.edu.gt.logistica.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import umg.edu.gt.logistica.dto.PedidoResponseDTO;

/**
 * Cliente Feign para consumir endpoints del Componente A.
 * Cumple con Dependency Inversion Principle (SOLID) - depende de abstracciones.
 * 
 * Este cliente permite completar el flujo circular de integración:
 * Componente C -> Componente A
 */
@FeignClient(name = "componente-a", url = "${componente.a.url:http://localhost:8081}")
public interface ComponenteAClient {
    
    /**
     * Consulta un pedido por su ID desde el Componente A.
     * 
     * @param id ID del pedido
     * @return PedidoResponseDTO con los datos del pedido
     */
    @GetMapping("/api/pedidos/{id}")
    PedidoResponseDTO obtenerPedido(@PathVariable("id") Long id);
}
