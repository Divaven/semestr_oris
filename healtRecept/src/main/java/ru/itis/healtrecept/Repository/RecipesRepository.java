
package ru.itis.healtrecept.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.healtrecept.Entity.Recipes;

import java.util.List;
import java.util.Optional;

public interface RecipesRepository extends JpaRepository<Recipes, Long> {
    Optional<Recipes> findByApiId(Long apiId);
    List<Recipes> findByTitleContaining(String titlePart);
}
