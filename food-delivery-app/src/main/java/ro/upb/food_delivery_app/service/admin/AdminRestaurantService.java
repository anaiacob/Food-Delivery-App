/** Clasa pentru gasirea, adaugarea, modificarea si stergerea informatiilor despre un restaurant
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.admin;

import ro.upb.food_delivery_app.model.Restaurant;
import ro.upb.food_delivery_app.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminRestaurantService {

    private final RestaurantRepository restaurantRepository;

    public AdminRestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public List<Restaurant> findRestaurants(String search) {

        if (search == null || search.isBlank()) {
            return restaurantRepository.findAllByOrderByNameAsc();
        }

        return restaurantRepository.findByNameContainingIgnoreCaseOrderByNameAsc(search);
    }

    public Restaurant findById(Long id) {
        return restaurantRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Restaurant inexistent"));
    }

    public void addRestaurant(String name, String description) {

        Restaurant restaurant = new Restaurant();
        restaurant.setName(name);
        restaurant.setDescription(description);

        restaurantRepository.save(restaurant);
    }

    public void updateRestaurant(Long id, String name, String description) {

        Restaurant restaurant = restaurantRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Restaurant inexistent"));

        restaurant.setName(name);
        restaurant.setDescription(description);

        restaurantRepository.save(restaurant);
    }

    public void deleteRestaurant(Long id) {
        restaurantRepository.deleteById(id);
    }
}