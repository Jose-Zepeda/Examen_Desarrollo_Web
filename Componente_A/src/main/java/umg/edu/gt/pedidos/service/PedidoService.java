package umg.edu.gt.pedidos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import umg.edu.gt.logistica.models.Producto;
import umg.edu.gt.logistica.utils.CalculosLogistica;
import umg.edu.gt.pedidos.client.ComponenteBClient;
import umg.edu.gt.pedidos.dto.*;
import umg.edu.gt.pedidos.entity.Cliente;
import umg.edu.gt.pedidos.entity.DetallePedido;
import umg.edu.gt.pedidos.entity.Pedido;
import umg.edu.gt.pedidos.exception.ResourceNotFoundException;
import umg.edu.gt.pedidos.repository.ClienteRepository;
import umg.edu.gt.pedidos.repository.PedidoRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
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
    private final ComponenteBClient componenteBClient;
    
    @Value("${facturacion.proveedor.id.default:1}")
    private Long proveedorIdDefault;
    
    @Value("${facturacion.impuesto.porcentaje:0.12}")
    private Double impuestoPorcentaje;
    
    @Value("${facturacion.dias.vencimiento:30}")
    private Integer diasVencimiento;
    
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
     * Genera automáticamente una factura en el Componente B.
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

        // Generar factura automáticamente
        try {
            // Usar el proveedorId del request si se proporcionó, sino usar el default
            Long proveedorIdParaFactura = request.getProveedorId() != null ? request.getProveedorId() : proveedorIdDefault;
            generarFacturaAutomatica(pedido, cliente, proveedorIdParaFactura);
        } catch (Exception e) {
            log.error("Error al generar factura automática para pedido {}: {}", codigo, e.getMessage());
            // No lanzamos la excepción para que el pedido se guarde aunque falle la factura
        }

        return convertirAResponseDTO(pedido);
    }

    /**
     * Genera una factura automáticamente en el Componente B.
     */
    private void generarFacturaAutomatica(Pedido pedido, Cliente cliente, Long proveedorId) {
        log.info("Generando factura automática para pedido: {} con proveedor ID: {}", pedido.getCodigo(), proveedorId);

        // Calcular impuesto (IVA 12%)
        BigDecimal subtotal = pedido.getTotal();
        BigDecimal impuestos = subtotal.multiply(BigDecimal.valueOf(impuestoPorcentaje));
        
        // Construir descripción con productos
        StringBuilder descripcion = new StringBuilder();
        descripcion.append("Factura automática - Pedido: ").append(pedido.getCodigo()).append("\n");
        descripcion.append("Cliente: ").append(cliente.getNombre()).append(" ").append(cliente.getApellido()).append("\n");
        descripcion.append("Productos:\n");
        pedido.getDetalles().forEach(detalle -> {
            descripcion.append("- ").append(detalle.getNombreProducto())
                    .append(" x").append(detalle.getCantidad())
                    .append(" = Q").append(detalle.getSubtotal())
                    .append("\n");
        });

        // Crear factura
        FacturaRequestDTO facturaRequest = FacturaRequestDTO.builder()
                .proveedorId(proveedorId)
                .numeroFactura(CalculosLogistica.generarCodigoUnico("FACT"))
                .fechaEmision(LocalDate.now())
                .fechaVencimiento(LocalDate.now().plusDays(diasVencimiento))
                .subtotal(subtotal)
                .impuestos(impuestos)
                .descuentos(BigDecimal.ZERO)
                .descripcion(descripcion.toString())
                .build();

        FacturaResponseDTO facturaCreada = componenteBClient.crearFactura(facturaRequest);
        log.info("Factura generada automáticamente: {} para proveedor ID: {}", facturaCreada.getNumeroFactura(), proveedorId);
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
