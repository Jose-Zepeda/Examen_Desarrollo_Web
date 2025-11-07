package umg.edu.gt.facturas.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import umg.edu.gt.facturas.dto.ProveedorRequestDTO;
import umg.edu.gt.facturas.dto.ProveedorResponseDTO;
import umg.edu.gt.facturas.entity.Proveedor;
import umg.edu.gt.facturas.exception.DuplicateResourceException;
import umg.edu.gt.facturas.exception.ResourceNotFoundException;
import umg.edu.gt.facturas.repository.ProveedorRepository;
import umg.edu.gt.logistica.utils.CalculosLogistica;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestión de Proveedores.
 * Principio Single Responsibility: Solo lógica de negocio de proveedores.
 * Principio Dependency Inversion: Depende de abstracciones (Repository).
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public List<ProveedorResponseDTO> obtenerTodos() {
        log.info("Obteniendo todos los proveedores");
        return proveedorRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public ProveedorResponseDTO obtenerPorId(Long id) {
        log.info("Obteniendo proveedor con ID: {}", id);
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + id));
        return convertirAResponseDTO(proveedor);
    }

    public ProveedorResponseDTO crear(ProveedorRequestDTO request) {
        log.info("Creando nuevo proveedor: {}", request.getNombreEmpresa());
        
        // Validar NIT único si se proporciona
        if (request.getNit() != null && proveedorRepository.existsByNit(request.getNit())) {
            throw new DuplicateResourceException("Ya existe un proveedor con el NIT: " + request.getNit());
        }

        Proveedor proveedor = Proveedor.builder()
                .codigoUnico(CalculosLogistica.generarCodigoUnico("PROV"))
                .nombreEmpresa(request.getNombreEmpresa())
                .nit(request.getNit())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .direccion(request.getDireccion())
                .contacto(request.getContacto())
                .activo(true)
                .build();

        Proveedor guardado = proveedorRepository.save(proveedor);
        log.info("Proveedor creado con ID: {}", guardado.getId());
        
        return convertirAResponseDTO(guardado);
    }

    public ProveedorResponseDTO actualizar(Long id, ProveedorRequestDTO request) {
        log.info("Actualizando proveedor con ID: {}", id);
        
        Proveedor proveedor = proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + id));

        // Validar NIT único si cambió
        if (request.getNit() != null && !request.getNit().equals(proveedor.getNit())) {
            if (proveedorRepository.existsByNit(request.getNit())) {
                throw new DuplicateResourceException("Ya existe un proveedor con el NIT: " + request.getNit());
            }
        }

        proveedor.setNombreEmpresa(request.getNombreEmpresa());
        proveedor.setNit(request.getNit());
        proveedor.setEmail(request.getEmail());
        proveedor.setTelefono(request.getTelefono());
        proveedor.setDireccion(request.getDireccion());
        proveedor.setContacto(request.getContacto());

        Proveedor actualizado = proveedorRepository.save(proveedor);
        log.info("Proveedor actualizado: {}", actualizado.getId());
        
        return convertirAResponseDTO(actualizado);
    }

    public void eliminar(Long id) {
        log.info("Eliminando proveedor con ID: {}", id);
        
        if (!proveedorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Proveedor no encontrado con ID: " + id);
        }

        proveedorRepository.deleteById(id);
        log.info("Proveedor eliminado: {}", id);
    }

    private ProveedorResponseDTO convertirAResponseDTO(Proveedor proveedor) {
        return ProveedorResponseDTO.builder()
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
