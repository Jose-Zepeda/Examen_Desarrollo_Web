package umg.edu.gt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import umg.edu.gt.logistica.utils.CalculosLogistica;
import umg.edu.gt.logistica.models.Producto;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * Unit tests para Componente C.
 */
public class AppTest {

    @Test
    public void testCalcularTotal() {
        List<Producto> productos = Arrays.asList(
            Producto.builder()
                .precio(BigDecimal.valueOf(100))
                .cantidad(2)
                .build(),
            Producto.builder()
                .precio(BigDecimal.valueOf(50))
                .cantidad(3)
                .build()
        );
        
        BigDecimal total = CalculosLogistica.calcularTotal(productos);
        assertEquals(BigDecimal.valueOf(350), total);
    }

    @Test
    public void testGenerarCodigoUnico() {
        String codigo = CalculosLogistica.generarCodigoUnico("PEDIDO");
        assertNotNull(codigo);
        assertTrue(codigo.startsWith("PEDIDO-"));
    }
}
