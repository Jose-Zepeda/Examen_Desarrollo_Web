package umg.edu.gt.facturas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import umg.edu.gt.facturas.dto.ProveedorRequestDTO;
import umg.edu.gt.facturas.dto.ProveedorResponseDTO;
import umg.edu.gt.facturas.service.ProveedorService;

import java.util.List;

/**
 * Controlador REST para gestión de Proveedores.
 * Principio Single Responsibility: Solo maneja peticiones HTTP de proveedores.
 */
@RestController
@RequestMapping("/api/proveedores")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class ProveedorController {

    private final ProveedorService proveedorService;

    @GetMapping
    public ResponseEntity<List<ProveedorResponseDTO>> obtenerTodos() {
        log.info("GET /api/proveedores - Obteniendo todos los proveedores");
        List<ProveedorResponseDTO> proveedores = proveedorService.obtenerTodos();
        return ResponseEntity.ok(proveedores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorResponseDTO> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/proveedores/{} - Obteniendo proveedor por ID", id);
        ProveedorResponseDTO proveedor = proveedorService.obtenerPorId(id);
        return ResponseEntity.ok(proveedor);
    }

    @PostMapping
    public ResponseEntity<ProveedorResponseDTO> crear(@Valid @RequestBody ProveedorRequestDTO request) {
        log.info("POST /api/proveedores - Creando nuevo proveedor");
        ProveedorResponseDTO proveedor = proveedorService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(proveedor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProveedorRequestDTO request) {
        log.info("PUT /api/proveedores/{} - Actualizando proveedor", id);
        ProveedorResponseDTO proveedor = proveedorService.actualizar(id, request);
        return ResponseEntity.ok(proveedor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DELETE /api/proveedores/{} - Eliminando proveedor", id);
        proveedorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
