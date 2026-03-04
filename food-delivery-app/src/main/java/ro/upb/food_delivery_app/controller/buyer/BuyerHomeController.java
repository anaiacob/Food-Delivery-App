/** Clasa pentru gestionarea request-urilor de la pagina home a utilizatorului Buyer
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.buyer;

import org.springframework.web.bind.annotation.RequestParam;
import ro.upb.food_delivery_app.service.buyer.BuyerRestaurantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/buyer")
public class BuyerHomeController {

    private final BuyerRestaurantService restaurantService;

    public BuyerHomeController(BuyerRestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping("/home")
    public String home(@RequestParam(required = false) String search,
                       Model model) {

        model.addAttribute("restaurants",
                restaurantService.findForBuyer(search));

        model.addAttribute("search", search);

        return "buyer/home";
    }
}

