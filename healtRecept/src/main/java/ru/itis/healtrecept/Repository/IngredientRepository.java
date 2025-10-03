
package ru.itis.healtrecept.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.healtrecept.Entity.Ingredients;

import java.util.Optional;

public interface IngredientRepository extends JpaRepository<Ingredients, Long> {
    Optional<Ingredients> findByName(String name);
}
