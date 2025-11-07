package umg.edu.gt.facturas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import umg.edu.gt.facturas.entity.Proveedor;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Proveedor.
 * Principio Interface Segregation: Define solo métodos necesarios.
 */
@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    
    Optional<Proveedor> findByCodigoUnico(String codigoUnico);
    
    Optional<Proveedor> findByNit(String nit);
    
    List<Proveedor> findByActivoTrue();
    
    boolean existsByNit(String nit);
}
