package ru.itis.healtrecept.Service;

import ru.itis.healtrecept.DTO.UserForm;
import ru.itis.healtrecept.Entity.Users;

public interface SignUpService {
    Users addUser(UserForm form);

}
