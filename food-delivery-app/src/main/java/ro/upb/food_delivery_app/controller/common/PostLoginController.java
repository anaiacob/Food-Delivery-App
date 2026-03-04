/** Clasa pentru gestionarea interfetei in functie de utilizator
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.common;

import ro.upb.food_delivery_app.model.User;
import ro.upb.food_delivery_app.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PostLoginController {

    private final UserRepository userRepository;

    public PostLoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/post-login")
    public String redirectAfterLogin(Authentication authentication) {

        User user = userRepository
                .findByUsername(authentication.getName())
                .orElseThrow();

        return user.getRole().name().equals("ADMIN")
                ? "redirect:/admin/dashboard"
                : "redirect:/buyer/home";
    }
}
