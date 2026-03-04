/** Clasa pentru gestionarea request-urilor de la pagina orders a utilizatorului Admin
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ro.upb.food_delivery_app.service.admin.AdminOrderService;

@Controller
@RequestMapping("/admin/orders")
@RequiredArgsConstructor
public class AdminOrderController {

    private final AdminOrderService adminOrderService;

    @GetMapping
    public String orders(Model model) {
        model.addAttribute(
                "orders",
                adminOrderService.getAllBuyerOrders()
        );
        return "admin/orders";
    }
}
