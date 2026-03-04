/** Clasa pentru plasarea comenzilor de către utilizatori
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.buyer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.upb.food_delivery_app.dto.CartItemDTO;
import ro.upb.food_delivery_app.dto.OrderViewDTO;
import ro.upb.food_delivery_app.model.Order;
import ro.upb.food_delivery_app.model.OrderItem;
import ro.upb.food_delivery_app.model.Product;
import ro.upb.food_delivery_app.model.User;
import ro.upb.food_delivery_app.repository.OrderItemRepository;
import ro.upb.food_delivery_app.repository.OrderRepository;
import ro.upb.food_delivery_app.repository.ProductRepository;
import ro.upb.food_delivery_app.repository.UserRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BuyerOrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;

    public BuyerOrderService(OrderRepository orderRepository, UserRepository userRepository, OrderItemRepository orderItemRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public void placeOrder(String username, List<CartItemDTO> items, BigDecimal total) {

        if (items == null || items.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found: " + username));

        Order order = new Order();
        order.setUser(user);
        order.setTotal(total);
        order.setCreatedAt(LocalDateTime.now());

        order = orderRepository.saveAndFlush(order);

        for (CartItemDTO cartItem : items) {
            Product product = productRepository.findById(cartItem.getProductId()).orElseThrow(() -> new IllegalStateException("Product not found: " + cartItem.getProductId()));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setPrice(product.getPrice());
            item.setQuantity(cartItem.getQuantity());

            orderItemRepository.save(item);
        }
    }

    public List<Order> getOrdersForUser(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return orderRepository.findByUser(user);
    }

    public List<OrderViewDTO> getAllOrders() {
        return orderRepository.findAllOrdersForView();
    }
}
