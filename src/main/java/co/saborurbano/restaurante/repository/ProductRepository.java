package co.saborurbano.restaurante.repository;
import co.saborurbano.restaurante.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product,Long> {
    @Override @EntityGraph(attributePaths="category") List<Product> findAll();
    @Override @EntityGraph(attributePaths="category") java.util.Optional<Product> findById(Long id);
    @EntityGraph(attributePaths="category") List<Product> findByAvailableTrueAndCategoryActiveTrue();
}
