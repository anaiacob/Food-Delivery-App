/** Clasa pentru accesul la datele restaurantelor si pentru asocierea cu entitatea Restaurant
 * @author Iacob Ana-Maria
 * @version 10 Ianuarie 2025
 */
package ro.upb.food_delivery_app.repository;

import ro.upb.food_delivery_app.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findAllByOrderByNameAsc();
    List<Restaurant> findByNameContainingIgnoreCaseOrderByNameAsc(String name);
}


