/** Clasa pentru gasirea, adaugarea, modificarea si stergerea informatiilor despre un produs
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.admin;

import ro.upb.food_delivery_app.model.Product;
import ro.upb.food_delivery_app.model.Restaurant;
import ro.upb.food_delivery_app.repository.ProductRepository;
import ro.upb.food_delivery_app.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class AdminProductService {

    private final ProductRepository productRepository;
    private final RestaurantRepository restaurantRepository;

    public AdminProductService(ProductRepository productRepository,
                               RestaurantRepository restaurantRepository) {
        this.productRepository = productRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public List<Product> findProducts(Long restaurantId, String search) {
        if (search == null || search.isBlank()) {
            return productRepository.findByRestaurantIdOrderByNameAsc(restaurantId);
        }
        return productRepository.findByRestaurantIdAndNameContainingIgnoreCaseOrderByNameAsc(restaurantId, search);
    }

    public void addProduct(Long restaurantId, String name, String description, Double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Prețul trebuie să fie mai mare decât 0");
        }

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow();

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(BigDecimal.valueOf(price));
        product.setRestaurant(restaurant);

        productRepository.save(product);
    }

    public void updateProduct(Long productId, String name, String description, Double price) {
        Product product = productRepository.findById(productId)
                .orElseThrow();

        product.setName(name);
        product.setDescription(description);
        product.setPrice(BigDecimal.valueOf(price));

        productRepository.save(product);
    }

    public void delete(Long productId) {
        productRepository.deleteById(productId);
    }
}
