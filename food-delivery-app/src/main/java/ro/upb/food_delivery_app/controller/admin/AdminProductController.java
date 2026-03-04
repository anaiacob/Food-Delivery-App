/** Clasa pentru gestionarea request-urilor de la pagina products a utilizatorului Admin
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.admin;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ro.upb.food_delivery_app.service.admin.AdminProductService;
import ro.upb.food_delivery_app.service.admin.AdminRestaurantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    private final AdminProductService productService;
    private final AdminRestaurantService restaurantService;

    public AdminProductController(AdminProductService productService, AdminRestaurantService restaurantService) {
        this.productService = productService;
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public String restaurants(@RequestParam(required = false) String search, Model model) {
        model.addAttribute("restaurants",
                restaurantService.findRestaurants(search));
        model.addAttribute("search", search);

        return "admin/products-restaurants";
    }

    @GetMapping("/{restaurantId}")
    public String products(@PathVariable Long restaurantId, @RequestParam(required = false) String search, Model model) {
        model.addAttribute("restaurant",
                restaurantService.findById(restaurantId));

        model.addAttribute("products",
                productService.findProducts(restaurantId, search));

        model.addAttribute("search", search);

        return "admin/products";
    }

    @PostMapping("/{restaurantId}/add")
    public String add(@PathVariable Long restaurantId, @RequestParam String name, @RequestParam String description, @RequestParam Double price, RedirectAttributes redirectAttributes) {
        try {
            productService.addProduct(restaurantId, name, description, price);
            redirectAttributes.addFlashAttribute(
                    "success", "Produsul a fost adăugat cu succes!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "warning", e.getMessage());
        }

        return "redirect:/admin/products/" + restaurantId;
    }

    @PostMapping("/{restaurantId}/edit/{productId}")
    public String edit(@PathVariable Long restaurantId, @PathVariable Long productId, @RequestParam String name, @RequestParam String description, @RequestParam Double price) {
        productService.updateProduct(productId, name, description, price);

        return "redirect:/admin/products/" + restaurantId;
    }

    @PostMapping("/{restaurantId}/delete/{productId}")
    public String delete(@PathVariable Long restaurantId, @PathVariable Long productId) {
        productService.delete(productId);

        return "redirect:/admin/products/" + restaurantId;
    }
}
