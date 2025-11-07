package umg.edu.gt.facturas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import umg.edu.gt.facturas.dto.FacturaRequestDTO;
import umg.edu.gt.facturas.dto.FacturaResponseDTO;
import umg.edu.gt.facturas.service.FacturaService;

import java.util.List;

/**
 * Controlador REST para gestión de Facturas.
 * Principio Single Responsibility: Solo maneja peticiones HTTP de facturas.
 */
@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class FacturaController {

    private final FacturaService facturaService;

    @GetMapping
    public ResponseEntity<List<FacturaResponseDTO>> obtenerTodas() {
        log.info("GET /api/facturas - Obteniendo todas las facturas");
        List<FacturaResponseDTO> facturas = facturaService.obtenerTodas();
        return ResponseEntity.ok(facturas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaResponseDTO> obtenerPorId(@PathVariable Long id) {
        log.info("GET /api/facturas/{} - Obteniendo factura por ID", id);
        FacturaResponseDTO factura = facturaService.obtenerPorId(id);
        return ResponseEntity.ok(factura);
    }

    @GetMapping("/proveedor/{proveedorId}")
    public ResponseEntity<List<FacturaResponseDTO>> obtenerPorProveedor(@PathVariable Long proveedorId) {
        log.info("GET /api/facturas/proveedor/{} - Obteniendo facturas por proveedor", proveedorId);
        List<FacturaResponseDTO> facturas = facturaService.obtenerPorProveedor(proveedorId);
        return ResponseEntity.ok(facturas);
    }

    @PostMapping
    public ResponseEntity<FacturaResponseDTO> crear(@Valid @RequestBody FacturaRequestDTO request) {
        log.info("POST /api/facturas - Creando nueva factura");
        FacturaResponseDTO factura = facturaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(factura);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<FacturaResponseDTO> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {
        log.info("PATCH /api/facturas/{}/estado - Actualizando estado a: {}", id, estado);
        FacturaResponseDTO factura = facturaService.actualizarEstado(id, estado);
        return ResponseEntity.ok(factura);
    }
}
