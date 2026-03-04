/** Clasa pentru gestionarea request-urilor de la paginile de login si register
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.controller.auth;

import ro.upb.food_delivery_app.dto.RegisterRequest;
import ro.upb.food_delivery_app.model.Role;
import ro.upb.food_delivery_app.model.User;
import ro.upb.food_delivery_app.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("register")
    public String registerForm(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute RegisterRequest registerRequest, BindingResult result, Model model) {
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            result.rejectValue("username", "error.username", "Username already exists");
        }

        if (result.hasErrors()) {
            return "auth/register";
        }

        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(Role.BUYER);
        user.setEnabled(true);

        userRepository.save(user);

        return "redirect:/auth/login?registered";
    }
}
