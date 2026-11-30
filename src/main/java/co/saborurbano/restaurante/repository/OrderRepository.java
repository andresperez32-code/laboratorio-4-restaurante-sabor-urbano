package co.saborurbano.restaurante.repository;
import co.saborurbano.restaurante.model.RestaurantOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;
public interface OrderRepository extends JpaRepository<RestaurantOrder,Long> {
    @Override @EntityGraph(attributePaths={"customer","items","items.product"}) List<RestaurantOrder> findAll();
}
