/** Clasa pentru gestionarea request-urilor de la pagina restaurants a utilizatorului Admin
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ro.upb.food_delivery_app.service.admin.AdminRestaurantService;

@Controller
@RequestMapping("/admin/restaurant")
public class AdminRestaurantController {

    private final AdminRestaurantService restaurantService;

    public AdminRestaurantController(AdminRestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public String restaurants(@RequestParam(required = false) String search, Model model) {
        model.addAttribute("restaurants",
                restaurantService.findRestaurants(search));
        model.addAttribute("search", search);

        return "admin/restaurant";
    }

    @PostMapping("/add")
    public String addRestaurant(@RequestParam String name, @RequestParam String description) {
        restaurantService.addRestaurant(name, description);
        return "redirect:/admin/restaurant";
    }

    @PostMapping("/edit/{id}")
    public String editRestaurant(@PathVariable Long id, @RequestParam String name, @RequestParam String description) {
        restaurantService.updateRestaurant(id, name, description);
        return "redirect:/admin/restaurant";
    }

    @PostMapping("/delete/{id}")
    public String deleteRestaurant(@PathVariable Long id) {
        restaurantService.deleteRestaurant(id);
        return "redirect:/admin/restaurant";
    }
}