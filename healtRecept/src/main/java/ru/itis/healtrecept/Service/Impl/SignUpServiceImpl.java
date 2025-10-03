package ru.itis.healtrecept.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import ru.itis.healtrecept.DTO.UserForm;
import ru.itis.healtrecept.Entity.Role;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Repository.UserRepository;
import ru.itis.healtrecept.Service.SignUpService;

import java.util.UUID;

@Component
@Service
public class SignUpServiceImpl implements SignUpService {

    @Autowired
    private UserRepository usersRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Users addUser(UserForm form) {

        Users user = Users.builder()
                .username(form.getUsername())
                .email(form.getEmail())
                .password(passwordEncoder.encode(form.getPassword()))
                .role(Role.USER)
                .build();
        Users saved = usersRepository.save(user);

        return saved;
    }
}
