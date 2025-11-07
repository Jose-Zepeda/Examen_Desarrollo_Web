package umg.edu.gt.pedidos.exception;

/**
 * Excepción para recursos no encontrados.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
