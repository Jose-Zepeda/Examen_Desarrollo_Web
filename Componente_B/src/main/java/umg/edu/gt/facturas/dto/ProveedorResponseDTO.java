package umg.edu.gt.facturas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para respuesta de Proveedor.
 * Principio Single Responsibility: Solo transferencia de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProveedorResponseDTO {

    private Long id;
    private String codigoUnico;
    private String nombreEmpresa;
    private String nit;
    private String email;
    private String telefono;
    private String direccion;
    private String contacto;
    private Boolean activo;
    private LocalDateTime fechaRegistro;
}
