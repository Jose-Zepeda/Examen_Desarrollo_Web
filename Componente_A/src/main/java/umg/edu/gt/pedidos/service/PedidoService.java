package umg.edu.gt.pedidos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import umg.edu.gt.logistica.models.Producto;
import umg.edu.gt.logistica.utils.CalculosLogistica;
import umg.edu.gt.pedidos.dto.DetallePedidoDTO;
import umg.edu.gt.pedidos.dto.PedidoRequestDTO;
import umg.edu.gt.pedidos.dto.PedidoResponseDTO;
import umg.edu.gt.pedidos.entity.Cliente;
import umg.edu.gt.pedidos.entity.DetallePedido;
import umg.edu.gt.pedidos.entity.Pedido;
import umg.edu.gt.pedidos.exception.ResourceNotFoundException;
import umg.edu.gt.pedidos.repository.ClienteRepository;
import umg.edu.gt.pedidos.repository.PedidoRepository;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio para gestión de pedidos.
 * Utiliza el Componente C para cálculos.
 * Cumple con Single Responsibility Principle.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Lista todos los pedidos.
     */
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPedidos() {
        log.info("Listando todos los pedidos");
        return pedidoRepository.findAll()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene un pedido por ID con todos sus detalles.
     */
    @Transactional(readOnly = true)
    public PedidoResponseDTO obtenerPedidoPorId(Long id) {
        log.info("Consultando pedido con ID: {}", id);
        Pedido pedido = pedidoRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));
        return convertirAResponseDTO(pedido);
    }

    /**
     * Obtiene un pedido por código.
     */
    @Transactional(readOnly = true)
    public PedidoResponseDTO obtenerPedidoPorCodigo(String codigo) {
        log.info("Consultando pedido con código: {}", codigo);
        Pedido pedido = pedidoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con código: " + codigo));
        return convertirAResponseDTO(pedido);
    }

    /**
     * Lista pedidos de un cliente específico.
     */
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPedidosPorCliente(Long clienteId) {
        log.info("Listando pedidos del cliente ID: {}", clienteId);
        return pedidoRepository.findByClienteId(clienteId)
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    /**
     * Registra un nuevo pedido.
     * Utiliza el Componente C para calcular el total.
     */
    public PedidoResponseDTO registrarPedido(PedidoRequestDTO request) {
        log.info("Registrando nuevo pedido para cliente ID: {}", request.getClienteId());

        // Validar que el cliente existe
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + request.getClienteId()));

        // Generar código único usando Componente C
        String codigo = CalculosLogistica.generarCodigoUnico("PEDIDO");

        // Convertir detalles a productos para calcular total con Componente C
        List<Producto> productos = request.getDetalles().stream()
                .map(detalle -> Producto.builder()
                        .codigo(detalle.getCodigoProducto())
                        .nombre(detalle.getNombreProducto())
                        .precio(detalle.getPrecioUnitario())
                        .cantidad(detalle.getCantidad())
                        .build())
                .collect(Collectors.toList());

        // Calcular total usando Componente C
        BigDecimal total = CalculosLogistica.calcularTotal(productos);

        // Crear pedido
        Pedido pedido = Pedido.builder()
                .codigo(codigo)
                .cliente(cliente)
                .total(total)
                .estado(Pedido.EstadoPedido.PENDIENTE)
                .observaciones(request.getObservaciones())
                .build();

        // Agregar detalles
        final Pedido pedidoFinal = pedido;
        request.getDetalles().forEach(detalleDTO -> {
            DetallePedido detalle = DetallePedido.builder()
                    .codigoProducto(detalleDTO.getCodigoProducto())
                    .nombreProducto(detalleDTO.getNombreProducto())
                    .cantidad(detalleDTO.getCantidad())
                    .precioUnitario(detalleDTO.getPrecioUnitario())
                    .descripcion(detalleDTO.getDescripcion())
                    .build();
            pedidoFinal.agregarDetalle(detalle);
        });

        pedido = pedidoRepository.save(pedidoFinal);
        log.info("Pedido registrado exitosamente con código: {}", codigo);

        return convertirAResponseDTO(pedido);
    }

    /**
     * Actualiza el estado de un pedido.
     */
    public PedidoResponseDTO actualizarEstadoPedido(Long id, Pedido.EstadoPedido nuevoEstado) {
        log.info("Actualizando estado del pedido ID: {} a {}", id, nuevoEstado);

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + id));

        pedido.setEstado(nuevoEstado);
        pedido = pedidoRepository.save(pedido);

        log.info("Estado del pedido actualizado exitosamente");
        return convertirAResponseDTO(pedido);
    }

    /**
     * Convierte entidad Pedido a DTO de respuesta.
     */
    private PedidoResponseDTO convertirAResponseDTO(Pedido pedido) {
        List<DetallePedidoDTO> detallesDTO = pedido.getDetalles().stream()
                .map(detalle -> DetallePedidoDTO.builder()
                        .codigoProducto(detalle.getCodigoProducto())
                        .nombreProducto(detalle.getNombreProducto())
                        .cantidad(detalle.getCantidad())
                        .precioUnitario(detalle.getPrecioUnitario())
                        .subtotal(detalle.getSubtotal())
                        .descripcion(detalle.getDescripcion())
                        .build())
                .collect(Collectors.toList());

        return PedidoResponseDTO.builder()
                .id(pedido.getId())
                .codigo(pedido.getCodigo())
                .clienteId(pedido.getCliente().getId())
                .clienteNombre(pedido.getCliente().getNombre() + " " + pedido.getCliente().getApellido())
                .detalles(detallesDTO)
                .total(pedido.getTotal())
                .estado(pedido.getEstado().name())
                .observaciones(pedido.getObservaciones())
                .fechaCreacion(pedido.getFechaCreacion().format(FORMATTER))
                .build();
    }
}
