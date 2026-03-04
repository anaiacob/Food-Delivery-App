/** Clasa pentru obtinerea produselor asociate unui restaurant si selectarea lor
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.buyer;

import ro.upb.food_delivery_app.model.Product;
import ro.upb.food_delivery_app.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BuyerProductService {

    private final ProductRepository productRepository;

    public BuyerProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAllAvailable() {
        return productRepository.findAll();
    }

    public List<Product> findForCurrentRestaurant() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Produs inexistent"));
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> findByRestaurant(Long restaurantId) {
        return productRepository.findByRestaurantIdOrderByNameAsc(restaurantId);
    }

}
