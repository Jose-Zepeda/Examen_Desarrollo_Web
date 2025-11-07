package umg.edu.gt.pedidos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import umg.edu.gt.pedidos.dto.ClienteRequestDTO;
import umg.edu.gt.pedidos.dto.ClienteResponseDTO;
import umg.edu.gt.pedidos.service.ClienteService;

import java.util.List;

/**
 * Controlador REST para gestión de clientes.
 * Cumple con Open/Closed Principle - abierto a extensión, cerrado a modificación.
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class ClienteController {

    private final ClienteService clienteService;

    /**
     * Lista todos los clientes activos.
     * GET /api/clientes
     * Respuesta: 200 OK
     */
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes() {
        log.info("GET /api/clientes - Listar todos los clientes");
        List<ClienteResponseDTO> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }

    /**
     * Obtiene un cliente por ID.
     * GET /api/clientes/{id}
     * Respuesta: 200 OK o 404 NOT FOUND
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> obtenerCliente(@PathVariable Long id) {
        log.info("GET /api/clientes/{} - Obtener cliente", id);
        ClienteResponseDTO cliente = clienteService.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    /**
     * Obtiene un cliente por código.
     * GET /api/clientes/codigo/{codigo}
     * Respuesta: 200 OK o 404 NOT FOUND
     */
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<ClienteResponseDTO> obtenerClientePorCodigo(@PathVariable String codigo) {
        log.info("GET /api/clientes/codigo/{} - Obtener cliente por código", codigo);
        ClienteResponseDTO cliente = clienteService.obtenerClientePorCodigo(codigo);
        return ResponseEntity.ok(cliente);
    }

    /**
     * Crea un nuevo cliente.
     * POST /api/clientes
     * Respuesta: 201 CREATED o 400 BAD REQUEST
     */
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> crearCliente(@Valid @RequestBody ClienteRequestDTO request) {
        log.info("POST /api/clientes - Crear nuevo cliente");
        ClienteResponseDTO cliente = clienteService.crearCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    /**
     * Actualiza un cliente existente.
     * PUT /api/clientes/{id}
     * Respuesta: 200 OK, 400 BAD REQUEST o 404 NOT FOUND
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> actualizarCliente(
            @PathVariable Long id,
            @Valid @RequestBody ClienteRequestDTO request) {
        log.info("PUT /api/clientes/{} - Actualizar cliente", id);
        ClienteResponseDTO cliente = clienteService.actualizarCliente(id, request);
        return ResponseEntity.ok(cliente);
    }

    /**
     * Elimina (desactiva) un cliente.
     * DELETE /api/clientes/{id}
     * Respuesta: 204 NO CONTENT o 404 NOT FOUND
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        log.info("DELETE /api/clientes/{} - Eliminar cliente", id);
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
