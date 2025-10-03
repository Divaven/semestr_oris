package ru.itis.healtrecept.Service;

import ru.itis.healtrecept.DTO.UserForm;
import ru.itis.healtrecept.Entity.Users;

import java.util.Optional;

public interface UserService {
    Users save(UserForm form);
    Optional<Users> findByEmail(String email);
}
