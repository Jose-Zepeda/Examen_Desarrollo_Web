package umg.edu.gt.facturas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import umg.edu.gt.facturas.entity.Factura;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Factura.
 * Principio Interface Segregation: Define solo métodos necesarios.
 */
@Repository
public interface FacturaRepository extends JpaRepository<Factura, Long> {
    
    Optional<Factura> findByCodigoUnico(String codigoUnico);
    
    Optional<Factura> findByNumeroFactura(String numeroFactura);
    
    List<Factura> findByProveedorId(Long proveedorId);
    
    List<Factura> findByEstado(Factura.EstadoFactura estado);
    
    boolean existsByNumeroFactura(String numeroFactura);
}
