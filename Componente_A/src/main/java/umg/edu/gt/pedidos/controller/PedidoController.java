package umg.edu.gt.pedidos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import umg.edu.gt.pedidos.dto.PedidoRequestDTO;
import umg.edu.gt.pedidos.dto.PedidoResponseDTO;
import umg.edu.gt.pedidos.entity.Pedido;
import umg.edu.gt.pedidos.service.PedidoService;

import java.util.List;

/**
 * Controlador REST para gestión de pedidos.
 * Cumple con códigos de respuesta HTTP correctos (201, 400, 404).
 */
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    /**
     * Lista todos los pedidos.
     * GET /api/pedidos
     * Respuesta: 200 OK
     */
    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> listarPedidos() {
        log.info("GET /api/pedidos - Listar todos los pedidos");
        List<PedidoResponseDTO> pedidos = pedidoService.listarPedidos();
        return ResponseEntity.ok(pedidos);
    }

    /**
     * Obtiene un pedido por ID.
     * GET /api/pedidos/{id}
     * Respuesta: 200 OK o 404 NOT FOUND
     */
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> obtenerPedido(@PathVariable Long id) {
        log.info("GET /api/pedidos/{} - Obtener pedido", id);
        PedidoResponseDTO pedido = pedidoService.obtenerPedidoPorId(id);
        return ResponseEntity.ok(pedido);
    }

    /**
     * Obtiene un pedido por código.
     * GET /api/pedidos/codigo/{codigo}
     * Respuesta: 200 OK o 404 NOT FOUND
     */
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<PedidoResponseDTO> obtenerPedidoPorCodigo(@PathVariable String codigo) {
        log.info("GET /api/pedidos/codigo/{} - Obtener pedido por código", codigo);
        PedidoResponseDTO pedido = pedidoService.obtenerPedidoPorCodigo(codigo);
        return ResponseEntity.ok(pedido);
    }

    /**
     * Lista pedidos de un cliente específico.
     * GET /api/pedidos/cliente/{clienteId}
     * Respuesta: 200 OK
     */
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PedidoResponseDTO>> listarPedidosPorCliente(@PathVariable Long clienteId) {
        log.info("GET /api/pedidos/cliente/{} - Listar pedidos del cliente", clienteId);
        List<PedidoResponseDTO> pedidos = pedidoService.listarPedidosPorCliente(clienteId);
        return ResponseEntity.ok(pedidos);
    }

    /**
     * Registra un nuevo pedido.
     * POST /api/pedidos
     * Respuesta: 201 CREATED o 400 BAD REQUEST
     */
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> registrarPedido(@Valid @RequestBody PedidoRequestDTO request) {
        log.info("POST /api/pedidos - Registrar nuevo pedido");
        PedidoResponseDTO pedido = pedidoService.registrarPedido(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    /**
     * Actualiza el estado de un pedido.
     * PATCH /api/pedidos/{id}/estado
     * Respuesta: 200 OK o 404 NOT FOUND
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoResponseDTO> actualizarEstado(
            @PathVariable Long id,
            @RequestParam Pedido.EstadoPedido estado) {
        log.info("PATCH /api/pedidos/{}/estado - Actualizar estado a {}", id, estado);
        PedidoResponseDTO pedido = pedidoService.actualizarEstadoPedido(id, estado);
        return ResponseEntity.ok(pedido);
    }
}
