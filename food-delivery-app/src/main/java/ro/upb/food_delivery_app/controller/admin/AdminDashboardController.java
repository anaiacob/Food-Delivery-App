/** Clasa pentru gestionarea request-urilor de la pagina dashboard a utilizatorului Admin
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/admin/dashboard")
@Controller
@RequiredArgsConstructor
public class AdminDashboardController {

    @GetMapping
    public String dashboard() {
        return "admin/dashboard";
    }
}

