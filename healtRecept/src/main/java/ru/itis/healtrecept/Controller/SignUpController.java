package ru.itis.healtrecept.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.itis.healtrecept.DTO.UserForm;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Service.SignUpService;

@Controller
@RequiredArgsConstructor
public class SignUpController {

    private final SignUpService signUpService;

    @GetMapping("/signUp")
    public String getSignUpPage(@ModelAttribute("userForm") UserForm form) {
        return "sign_up_page";
    }

    @PostMapping("/signUp")
    public String signUp(@ModelAttribute("userForm") UserForm form) {
        Users user = signUpService.addUser(form);

        return "redirect:/signIn?registered";
    }
}
