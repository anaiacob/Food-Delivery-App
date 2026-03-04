/** Clasa pentru gestionarea request-urilor de la pagina cart a utilizatorului Buyer
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.buyer;

import org.springframework.security.core.Authentication;
import ro.upb.food_delivery_app.model.Product;
import ro.upb.food_delivery_app.service.buyer.BuyerOrderService;
import ro.upb.food_delivery_app.service.buyer.CartService;
import ro.upb.food_delivery_app.service.buyer.BuyerProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/buyer/cart")
@RequiredArgsConstructor
public class BuyerCartController {

    private final CartService cartService;
    private final BuyerProductService productService;
    private final BuyerOrderService orderService;

    @GetMapping
    public String cart(Model model) {
        model.addAttribute("items", cartService.getItems());
        model.addAttribute("subtotal", cartService.getSubtotal());
        model.addAttribute("total", cartService.getTotal());

        return "buyer/cart";
    }

    @PostMapping("/add/{id}")
    public String add(@PathVariable Long id, RedirectAttributes redirect) {
        Product product = productService.findById(id);
        cartService.add(product);

        redirect.addFlashAttribute("info",
                "Produs adăugat în coș");

        return "redirect:/buyer/cart";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestParam int quantity) {
        cartService.update(id, quantity);

        return "redirect:/buyer/cart";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        cartService.remove(id);

        return "redirect:/buyer/cart";
    }

    @PostMapping("/order")
    public String order(Authentication auth, RedirectAttributes ra) {
        orderService.placeOrder(
                auth.getName(),
                cartService.getItems(),
                cartService.getTotal()
        );
        cartService.clear();
        ra.addFlashAttribute("success", "Comanda a fost plasată");

        return "redirect:/buyer/home";
    }
}
