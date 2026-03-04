/** Clasa pentru gestionarea accesului la datele produselor si pentru asocierea cu entitatea Product
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.upb.food_delivery_app.model.Product;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByRestaurantId(Long restaurantId);
    List<Product> findByRestaurantIdOrderByNameAsc(Long restaurantId);
    List<Product> findByRestaurantIdAndNameContainingIgnoreCaseOrderByNameAsc(
            Long restaurantId, String name);
}
