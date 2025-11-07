package umg.edu.gt.pedidos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import umg.edu.gt.logistica.utils.CalculosLogistica;
import umg.edu.gt.pedidos.dto.ClienteRequestDTO;
import umg.edu.gt.pedidos.dto.ClienteResponseDTO;
import umg.edu.gt.pedidos.entity.Cliente;
import umg.edu.gt.pedidos.exception.ResourceNotFoundException;
import umg.edu.gt.pedidos.exception.DuplicateResourceException;
import umg.edu.gt.pedidos.repository.ClienteRepository;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestión de clientes.
 * Cumple con Single Responsibility Principle - solo gestiona lógica de clientes.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Obtiene todos los clientes activos.
     */
    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listarClientes() {
        log.info("Listando todos los clientes activos");
        return clienteRepository.findByActivoTrue()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un cliente por ID.
     */
    @Transactional(readOnly = true)
    public ClienteResponseDTO obtenerClientePorId(Long id) {
        log.info("Consultando cliente con ID: {}", id);
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
        return convertirAResponseDTO(cliente);
    }

    /**
     * Obtiene un cliente por código.
     */
    @Transactional(readOnly = true)
    public ClienteResponseDTO obtenerClientePorCodigo(String codigo) {
        log.info("Consultando cliente con código: {}", codigo);
        Cliente cliente = clienteRepository.findByCodigo(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con código: " + codigo));
        return convertirAResponseDTO(cliente);
    }

    /**
     * Crea un nuevo cliente usando el Componente C para generar código único.
     */
    public ClienteResponseDTO crearCliente(ClienteRequestDTO request) {
        log.info("Creando nuevo cliente: {}", request.getEmail());

        // Validar email único
        if (clienteRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Ya existe un cliente con el email: " + request.getEmail());
        }

        // Generar código único usando Componente C
        String codigo = CalculosLogistica.generarCodigoUnico("CLIENTE");

        Cliente cliente = Cliente.builder()
                .codigo(codigo)
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .direccion(request.getDireccion())
                .nit(request.getNit())
                .activo(true)
                .build();

        cliente = clienteRepository.save(cliente);
        log.info("Cliente creado exitosamente con código: {}", codigo);

        return convertirAResponseDTO(cliente);
    }

    /**
     * Actualiza un cliente existente.
     */
    public ClienteResponseDTO actualizarCliente(Long id, ClienteRequestDTO request) {
        log.info("Actualizando cliente ID: {}", id);

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));

        // Validar email único si cambió
        if (!cliente.getEmail().equals(request.getEmail()) &&
                clienteRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Ya existe un cliente con el email: " + request.getEmail());
        }

        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setDireccion(request.getDireccion());
        cliente.setNit(request.getNit());

        cliente = clienteRepository.save(cliente);
        log.info("Cliente actualizado exitosamente: {}", cliente.getCodigo());

        return convertirAResponseDTO(cliente);
    }

    /**
     * Desactiva un cliente (borrado lógico).
     */
    public void eliminarCliente(Long id) {
        log.info("Desactivando cliente ID: {}", id);

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));

        cliente.setActivo(false);
        clienteRepository.save(cliente);

        log.info("Cliente desactivado exitosamente: {}", cliente.getCodigo());
    }

    /**
     * Convierte entidad Cliente a DTO de respuesta.
     */
    private ClienteResponseDTO convertirAResponseDTO(Cliente cliente) {
        return ClienteResponseDTO.builder()
                .id(cliente.getId())
                .codigo(cliente.getCodigo())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .email(cliente.getEmail())
                .telefono(cliente.getTelefono())
                .direccion(cliente.getDireccion())
                .nit(cliente.getNit())
                .activo(cliente.getActivo())
                .fechaCreacion(cliente.getFechaCreacion().format(FORMATTER))
                .build();
    }
}
