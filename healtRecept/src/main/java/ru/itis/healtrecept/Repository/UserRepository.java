
package ru.itis.healtrecept.Repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.healtrecept.Entity.Users;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {

    @EntityGraph(attributePaths = {"favoriteRecipes"})
    Optional<Users> findByEmail(String email);
}
