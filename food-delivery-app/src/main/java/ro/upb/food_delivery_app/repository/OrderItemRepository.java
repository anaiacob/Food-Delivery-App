/** Clasa pentru gestionarea elementelor individuale ale comenzilor si pentru asocierea cu entitatea OrderItem
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.repository;

import ro.upb.food_delivery_app.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
