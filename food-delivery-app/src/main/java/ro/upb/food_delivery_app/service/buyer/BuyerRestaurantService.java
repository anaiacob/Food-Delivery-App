/** Clasa pentru obtinerea listei de rastaurante
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.buyer;

import ro.upb.food_delivery_app.model.Product;
import ro.upb.food_delivery_app.model.Restaurant;
import ro.upb.food_delivery_app.repository.ProductRepository;
import ro.upb.food_delivery_app.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class BuyerRestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final ProductRepository productRepository;

    public BuyerRestaurantService(RestaurantRepository restaurantRepository,
                                  ProductRepository productRepository) {
        this.restaurantRepository = restaurantRepository;
        this.productRepository = productRepository;
    }

    public List<Restaurant> findAll(String search, String sort) {
        List<Restaurant> restaurants = restaurantRepository.findAll();

        if (search != null && !search.isBlank()) {
            restaurants = restaurants.stream()
                    .filter(r -> r.getName().toLowerCase().contains(search.toLowerCase()))
                    .toList();
        }

        if ("name_desc".equals(sort)) {
            restaurants = restaurants.stream()
                    .sorted(Comparator.comparing(Restaurant::getName).reversed())
                    .toList();
        } else {
            restaurants = restaurants.stream()
                    .sorted(Comparator.comparing(Restaurant::getName))
                    .toList();
        }

        return restaurants;
    }

    public Restaurant findById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow();
    }

    public List<Product> findProducts(Long restaurantId, String sort) {
        List<Product> products =
                productRepository.findByRestaurantId(restaurantId);

        if ("price_desc".equals(sort)) {
            products = products.stream()
                    .sorted(Comparator.comparing(Product::getPrice).reversed())
                    .toList();
        } else if ("name_asc".equals(sort)) {
            products = products.stream()
                    .sorted(Comparator.comparing(Product::getName))
                    .toList();
        } else if ("name_desc".equals(sort)) {
            products = products.stream()
                    .sorted(Comparator.comparing(Product::getName).reversed())
                    .toList();
        } else {
            products = products.stream()
                    .sorted(Comparator.comparing(Product::getPrice))
                    .toList();
        }

        return products;
    }

    public List<Restaurant> findForBuyer(String search) {

        if (search == null || search.isBlank()) {
            return restaurantRepository.findAllByOrderByNameAsc();
        }

        return restaurantRepository
                .findByNameContainingIgnoreCaseOrderByNameAsc(search);
    }
}
