package umg.edu.gt.facturas.exception;

/**
 * Excepción para recurso no encontrado.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
