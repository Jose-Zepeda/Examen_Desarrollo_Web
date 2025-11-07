package umg.edu.gt.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import umg.edu.gt.pedidos.dto.FacturaRequestDTO;
import umg.edu.gt.pedidos.dto.FacturaResponseDTO;

/**
 * Cliente Feign para comunicarse con el Componente B (Facturas).
 * Permite la integración entre microservicios.
 */
@FeignClient(name = "componente-b", url = "${componente.b.url:http://localhost:8082}")
public interface ComponenteBClient {

    @PostMapping("/api/facturas")
    FacturaResponseDTO crearFactura(@RequestBody FacturaRequestDTO request);
}
