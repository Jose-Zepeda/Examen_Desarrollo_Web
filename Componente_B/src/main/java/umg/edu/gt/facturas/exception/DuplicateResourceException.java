package umg.edu.gt.facturas.exception;

/**
 * Excepción para recurso duplicado.
 */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
