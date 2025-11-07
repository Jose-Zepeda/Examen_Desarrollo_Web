package umg.edu.gt.pedidos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para respuesta de cliente.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResponseDTO {

    private Long id;
    private String codigo;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;
    private String nit;
    private Boolean activo;
    private String fechaCreacion;
}
