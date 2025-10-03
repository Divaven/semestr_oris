
package ru.itis.healtrecept.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.itis.healtrecept.Entity.Recipes;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Service.UserService;

import java.security.Principal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
public class AccountController {

    private final UserService userService;

    @Autowired
    public AccountController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/account")
    public String accountPage(Model model, Principal principal) {
        String email = principal.getName();

        Optional<Users> maybeUser = userService.findByEmail(email);
        Users user = maybeUser.orElseThrow(() ->
                new IllegalArgumentException("Пользователь с email " + email + " не найден")
        );

        List<Recipes> favorites = user.getFavoriteRecipes();
        if (favorites == null) {
            favorites = Collections.emptyList();
        }

        model.addAttribute("user", user);
        model.addAttribute("favoriteRecipes", favorites);

        return "account";
    }
}
