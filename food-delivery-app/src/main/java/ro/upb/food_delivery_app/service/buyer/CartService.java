/** Clasa pentru gestionarea cosului de cumparaturi
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.buyer;

import org.springframework.web.context.annotation.SessionScope;
import ro.upb.food_delivery_app.dto.CartItemDTO;
import org.springframework.stereotype.Service;
import ro.upb.food_delivery_app.model.Product;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class CartService {

    private final List<CartItemDTO> items = new ArrayList<>();
    private final List<CartItemDTO> cartItems = new ArrayList<>();

    public List<CartItemDTO> getItems() {
        return items;
    }

    public void add(Product product) {
        for (CartItemDTO item : items) {
            if (item.getProductId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }

        items.add(new CartItemDTO(
                product.getId(),
                product.getName(),
                1,
                product.getPrice()
        ));
    }

    public void update(Long productId, int quantity) {
        items.stream()
                .filter(i -> i.getProductId().equals(productId))
                .findFirst()
                .ifPresent(i -> i.setQuantity(quantity));
    }

    public void remove(Long productId) {
        items.removeIf(i -> i.getProductId().equals(productId));
    }

    public BigDecimal getSubtotal() {
        return items.stream()
                .map(CartItemDTO::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTotal() {
        return getSubtotal();
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<CartItemDTO> getCartItems() {
        return cartItems;
    }

    public void addToCart(Long productId, String name, BigDecimal price) {

        for (CartItemDTO item : cartItems) {
            if (item.getProductId().equals(productId)) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }

        cartItems.add(new CartItemDTO(productId, name, 1, price));
    }

}