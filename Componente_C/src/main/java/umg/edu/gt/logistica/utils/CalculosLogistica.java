package umg.edu.gt.logistica.utils;

import umg.edu.gt.logistica.models.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * Clase de utilidades para cálculos logísticos.
 * Cumple con principios SOLID:
 * - Single Responsibility: solo maneja cálculos y generación de códigos
 * - Open/Closed: extensible para nuevos tipos de cálculos
 */
public class CalculosLogistica {
    
    private static final Logger logger = LoggerFactory.getLogger(CalculosLogistica.class);
    
    /**
     * Calcula el total de una lista de productos sumando todos los subtotales.
     * 
     * @param productos Lista de productos a calcular
     * @return BigDecimal con el total calculado
     * @throws IllegalArgumentException si la lista es null
     */
    public static BigDecimal calcularTotal(List<Producto> productos) {
        if (productos == null) {
            logger.error("La lista de productos no puede ser null");
            throw new IllegalArgumentException("La lista de productos no puede ser null");
        }
        
        logger.info("Calculando total para {} productos", productos.size());
        
        BigDecimal total = productos.stream()
                .map(Producto::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        logger.info("Total calculado: {}", total);
        return total;
    }
    
    /**
     * Genera un código único basado en el tipo de entidad.
     * Formato: [TIPO]-[TIMESTAMP]-[UUID_CORTO]
     * Ejemplo: PEDIDO-20251106143022-A3F9
     * 
     * @param tipoEntidad Tipo de entidad (PEDIDO, FACTURA, CLIENTE, PROVEEDOR, etc.)
     * @return String con el código único generado
     * @throws IllegalArgumentException si tipoEntidad es null o vacío
     */
    public static String generarCodigoUnico(String tipoEntidad) {
        if (tipoEntidad == null || tipoEntidad.trim().isEmpty()) {
            logger.error("El tipo de entidad no puede ser null o vacío");
            throw new IllegalArgumentException("El tipo de entidad no puede ser null o vacío");
        }
        
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        
        String uuidCorto = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
        
        String codigo = String.format("%s-%s-%s", 
                tipoEntidad.toUpperCase(), 
                timestamp, 
                uuidCorto);
        
        logger.info("Código único generado: {}", codigo);
        return codigo;
    }
    
    /**
     * Calcula el promedio del precio de una lista de productos.
     * 
     * @param productos Lista de productos
     * @return BigDecimal con el promedio calculado
     */
    public static BigDecimal calcularPrecioPromedio(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal suma = productos.stream()
                .map(Producto::getPrecio)
                .filter(precio -> precio != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        return suma.divide(BigDecimal.valueOf(productos.size()), 2, BigDecimal.ROUND_HALF_UP);
    }
    
    /**
     * Calcula la cantidad total de productos en una lista.
     * 
     * @param productos Lista de productos
     * @return Integer con la cantidad total
     */
    public static Integer calcularCantidadTotal(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            return 0;
        }
        
        return productos.stream()
                .map(Producto::getCantidad)
                .filter(cantidad -> cantidad != null)
                .reduce(0, Integer::sum);
    }
}
