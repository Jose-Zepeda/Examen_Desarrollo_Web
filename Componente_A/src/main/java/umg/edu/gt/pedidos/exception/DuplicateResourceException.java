package umg.edu.gt.pedidos.exception;

/**
 * Excepción para recursos duplicados.
 */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
