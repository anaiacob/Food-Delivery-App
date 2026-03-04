/** Clasa pentru gestionarea request-urilor de la pagina restaurant a utilizatorului Buyer
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.buyer;

import ro.upb.food_delivery_app.model.Product;
import ro.upb.food_delivery_app.service.buyer.BuyerProductService;
import ro.upb.food_delivery_app.service.buyer.BuyerRestaurantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ro.upb.food_delivery_app.service.buyer.CartService;

@Controller
@RequestMapping("/buyer/restaurant")
public class BuyerRestaurantController {

    private final BuyerRestaurantService restaurantService;
    private final BuyerProductService productService;
    private final CartService cartService;

    public BuyerRestaurantController(BuyerRestaurantService restaurantService,
                                     BuyerProductService productService, CartService cartService) {
        this.restaurantService = restaurantService;
        this.productService = productService;
        this.cartService = cartService;
    }

    @GetMapping("/{id}/menu")
    public String menu(@PathVariable Long id, Model model) {

        model.addAttribute("restaurant",
                restaurantService.findById(id));

        model.addAttribute("products",
                productService.findByRestaurant(id));

        return "buyer/menu";
    }

    @PostMapping("/menu/add/{id}")
    public String addToCart(@PathVariable Long id) {

        Product product = productService.findById(id);

        cartService.addToCart(
                product.getId(),
                product.getName(),
                product.getPrice()
        );

        return "redirect:/buyer/cart";
    }
}