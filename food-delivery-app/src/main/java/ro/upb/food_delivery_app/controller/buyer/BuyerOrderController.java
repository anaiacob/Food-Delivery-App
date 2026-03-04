/** Clasa pentru gestionarea request-urilor de la pagina order a utilizatorului Buyer
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.buyer;

import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ro.upb.food_delivery_app.service.buyer.BuyerOrderService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/buyer/orders")
@RequiredArgsConstructor
public class BuyerOrderController {

    private final BuyerOrderService buyerOrderService;

    @GetMapping
    public String orders(Model model) {
        model.addAttribute("orders", buyerOrderService.getAllOrders());

        return "buyer/orders";
    }
}



