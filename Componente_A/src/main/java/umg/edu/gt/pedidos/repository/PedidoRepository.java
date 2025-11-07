package umg.edu.gt.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import umg.edu.gt.pedidos.entity.Pedido;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para Pedido.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    Optional<Pedido> findByCodigo(String codigo);

    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByEstado(Pedido.EstadoPedido estado);

    @Query("SELECT p FROM Pedido p JOIN FETCH p.cliente LEFT JOIN FETCH p.detalles WHERE p.id = :id")
    Optional<Pedido> findByIdWithDetails(Long id);

    boolean existsByCodigo(String codigo);
}
