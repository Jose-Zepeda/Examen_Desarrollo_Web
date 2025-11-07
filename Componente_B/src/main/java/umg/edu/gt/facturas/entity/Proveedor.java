package umg.edu.gt.facturas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entidad Proveedor - Representa un proveedor en el sistema.
 * Principio Single Responsibility: Solo maneja datos de proveedores.
 */
@Entity
@Table(name = "proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigoUnico;

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Column(nullable = false, length = 200)
    private String nombreEmpresa;

    @Column(length = 20)
    private String nit;

    @Email(message = "Email debe ser válido")
    @Column(length = 100)
    private String email;

    @Column(length = 20)
    private String telefono;

    @Column(length = 300)
    private String direccion;

    @Column(length = 100)
    private String contacto;

    @Builder.Default
    @Column(nullable = false)
    private Boolean activo = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    @PrePersist
    protected void onCreate() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
    }
}
