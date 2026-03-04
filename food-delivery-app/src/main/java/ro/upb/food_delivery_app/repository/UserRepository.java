/** Clasa pentru gestionarea accesului la datele utilizatorilor si pentru asocierea cu entitatea User
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.repository;

import ro.upb.food_delivery_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

