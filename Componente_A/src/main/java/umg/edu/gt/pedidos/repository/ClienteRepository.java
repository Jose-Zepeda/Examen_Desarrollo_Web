package umg.edu.gt.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import umg.edu.gt.pedidos.entity.Cliente;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para Cliente.
 * Cumple con Interface Segregation Principle.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByCodigo(String codigo);

    Optional<Cliente> findByEmail(String email);

    List<Cliente> findByActivoTrue();

    boolean existsByEmail(String email);

    boolean existsByCodigo(String codigo);
}
