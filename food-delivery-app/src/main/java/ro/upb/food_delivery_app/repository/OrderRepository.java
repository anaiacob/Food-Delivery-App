/** Clasa pentru accesul la datele comenzilor si pentru asocierea cu entitatea Order
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.repository;

import org.springframework.data.jpa.repository.Query;
import ro.upb.food_delivery_app.dto.AdminOrderViewDTO;
import ro.upb.food_delivery_app.dto.OrderViewDTO;
import ro.upb.food_delivery_app.model.Order;
import ro.upb.food_delivery_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

    @Query("""
        SELECT new ro.upb.food_delivery_app.dto.OrderViewDTO(
            o.id,
            u.username,
            o.total,
            o.createdAt
        )
        FROM Order o
        JOIN o.user u
        ORDER BY o.createdAt DESC
    """)
    List<OrderViewDTO> findAllOrdersForView();
    @Query("""
        SELECT new ro.upb.food_delivery_app.dto.AdminOrderViewDTO(
            o.id,
            u.username,
            o.total,
            o.createdAt
        )
        FROM Order o
        JOIN o.user u
        WHERE u.role = 'BUYER'
        ORDER BY o.createdAt DESC
    """)
    List<AdminOrderViewDTO> findAllBuyerOrdersForAdmin();
}


