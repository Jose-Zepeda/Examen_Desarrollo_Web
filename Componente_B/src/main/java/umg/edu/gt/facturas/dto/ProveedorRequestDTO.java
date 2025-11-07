package umg.edu.gt.facturas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para solicitud de creación/actualización de Proveedor.
 * Principio Single Responsibility: Solo transferencia de datos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProveedorRequestDTO {

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    private String nombreEmpresa;

    private String nit;

    @Email(message = "Email debe ser válido")
    private String email;

    private String telefono;

    private String direccion;

    private String contacto;
}
