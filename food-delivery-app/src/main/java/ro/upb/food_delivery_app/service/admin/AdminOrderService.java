/** Clasa pentru afisarea informatiilor despre toate comenzile
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.service.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ro.upb.food_delivery_app.dto.AdminOrderViewDTO;
import ro.upb.food_delivery_app.repository.OrderRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminOrderService {

    private final OrderRepository orderRepository;

    public List<AdminOrderViewDTO> getAllBuyerOrders() {
        return orderRepository.findAllBuyerOrdersForAdmin();
    }
}
