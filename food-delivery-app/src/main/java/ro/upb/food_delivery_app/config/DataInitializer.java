/** Clasa pentru a initializa datele la pornirea aplicatiei
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.config;

import ro.upb.food_delivery_app.model.Role;
import ro.upb.food_delivery_app.model.User;
import ro.upb.food_delivery_app.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {

        if (userRepository.findByUsername("admin").isEmpty()) {

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);

            userRepository.save(admin);
        }

        if (userRepository.findByUsername("buyer").isEmpty()) {

            User buyer = new User();
            buyer.setUsername("buyer");
            buyer.setPassword(passwordEncoder.encode("buyer123"));
            buyer.setRole(Role.BUYER);
            buyer.setEnabled(true);

            userRepository.save(buyer);
        }
    }
}
