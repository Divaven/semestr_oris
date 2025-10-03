
package ru.itis.healtrecept.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.healtrecept.Entity.Tags;

import java.util.Optional;

public interface TagsRepository extends JpaRepository<Tags, Long> {
    Optional<Tags> findByName(String name);
}
