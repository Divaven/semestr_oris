package ru.itis.healtrecept.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.healtrecept.Entity.Profile;
import ru.itis.healtrecept.Entity.Users;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByUser(Users user);
}
