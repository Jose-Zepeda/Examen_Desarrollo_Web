package umg.edu.gt.facturas.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import umg.edu.gt.facturas.dto.FacturaRequestDTO;
import umg.edu.gt.facturas.dto.FacturaResponseDTO;
import umg.edu.gt.facturas.entity.Factura;
import umg.edu.gt.facturas.entity.Proveedor;
import umg.edu.gt.facturas.exception.DuplicateResourceException;
import umg.edu.gt.facturas.exception.ResourceNotFoundException;
import umg.edu.gt.facturas.repository.FacturaRepository;
import umg.edu.gt.facturas.repository.ProveedorRepository;
import umg.edu.gt.logistica.utils.CalculosLogistica;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestión de Facturas.
 * Principio Single Responsibility: Solo lógica de negocio de facturas.
 * Principio Dependency Inversion: Depende de abstracciones (Repository).
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class FacturaService {

    private final FacturaRepository facturaRepository;
    private final ProveedorRepository proveedorRepository;

    public List<FacturaResponseDTO> obtenerTodas() {
        log.info("Obteniendo todas las facturas");
        return facturaRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public FacturaResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo factura con ID: {}", id);
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con ID: " + id));
        return convertirAResponseDTO(factura);
    }

    public List<FacturaResponseDTO> obtenerPorProveedor(Long proveedorId) {
        log.info("Obteniendo facturas del proveedor: {}", proveedorId);
        return facturaRepository.findByProveedorId(proveedorId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public FacturaResponseDTO crear(FacturaRequestDTO request) {
        log.info("Creando nueva factura: {}", request.getNumeroFactura());
        
        // Validar número de factura único
        if (facturaRepository.existsByNumeroFactura(request.getNumeroFactura())) {
            throw new DuplicateResourceException("Ya existe una factura con el número: " + request.getNumeroFactura());
        }

        // Validar que el proveedor existe
        Proveedor proveedor = proveedorRepository.findById(request.getProveedorId())
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + request.getProveedorId()));

        Factura factura = Factura.builder()
                .codigoUnico(CalculosLogistica.generarCodigoUnico("FACT"))
                .proveedor(proveedor)
                .numeroFactura(request.getNumeroFactura())
                .fechaEmision(request.getFechaEmision())
                .fechaVencimiento(request.getFechaVencimiento())
                .subtotal(request.getSubtotal())
                .impuestos(request.getImpuestos())
                .descuentos(request.getDescuentos())
                .descripcion(request.getDescripcion())
                .estado(Factura.EstadoFactura.PENDIENTE)
                .build();

        Factura guardada = facturaRepository.save(factura);
        log.info("Factura creada con ID: {}", guardada.getId());
        
        return convertirAResponseDTO(guardada);
    }

    public FacturaResponseDTO actualizarEstado(Long id, String nuevoEstado) {
        log.info("Actualizando estado de factura {} a {}", id, nuevoEstado);
        
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con ID: " + id));

        try {
            Factura.EstadoFactura estado = Factura.EstadoFactura.valueOf(nuevoEstado.toUpperCase());
            factura.setEstado(estado);
            
            Factura actualizada = facturaRepository.save(factura);
            log.info("Estado de factura actualizado: {}", actualizada.getId());
            
            return convertirAResponseDTO(actualizada);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Estado inválido: " + nuevoEstado);
        }
    }

    private FacturaResponseDTO convertirAResponseDTO(Factura factura) {
        return FacturaResponseDTO.builder()
                .id(factura.getId())
                .codigoUnico(factura.getCodigoUnico())
                .proveedorId(factura.getProveedor().getId())
                .proveedor(convertirProveedorADTO(factura.getProveedor()))
                .numeroFactura(factura.getNumeroFactura())
                .fechaEmision(factura.getFechaEmision())
                .fechaVencimiento(factura.getFechaVencimiento())
                .subtotal(factura.getSubtotal())
                .impuestos(factura.getImpuestos())
                .descuentos(factura.getDescuentos())
                .total(factura.getTotal())
                .estado(factura.getEstado())
                .descripcion(factura.getDescripcion())
                .fechaRegistro(factura.getFechaRegistro())
                .build();
    }

    private umg.edu.gt.facturas.dto.ProveedorResponseDTO convertirProveedorADTO(Proveedor proveedor) {
        return umg.edu.gt.facturas.dto.ProveedorResponseDTO.builder()
                .id(proveedor.getId())
                .codigoUnico(proveedor.getCodigoUnico())
                .nombreEmpresa(proveedor.getNombreEmpresa())
                .nit(proveedor.getNit())
                .email(proveedor.getEmail())
                .telefono(proveedor.getTelefono())
                .direccion(proveedor.getDireccion())
                .contacto(proveedor.getContacto())
                .activo(proveedor.getActivo())
                .fechaRegistro(proveedor.getFechaRegistro())
                .build();
    }
}
