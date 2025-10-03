package ru.itis.healtrecept.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.itis.healtrecept.DTO.RecipeDto;
import ru.itis.healtrecept.Security.details.UserDetailsImpl;
import ru.itis.healtrecept.Service.RecipeService;

import java.util.List;

@Controller
@RequestMapping("/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    // Показываем форму поиска
    @GetMapping("/search")
    public String searchForm(@RequestParam(value = "query", required = false) String query,
                             Model model) {
        model.addAttribute("query", query);
        return "search";
    }

    // Обрабатываем сабмит формы
    @PostMapping("/search")
    public String doSearch(@RequestParam("query") String query,
                           Model model,
                           @AuthenticationPrincipal UserDetailsImpl userDetails) {
        List<RecipeDto> results = recipeService.searchRecipes(query);
        model.addAttribute("results", results);
        model.addAttribute("query", query);
        return "search";
    }

    @GetMapping("/{id}")
    public String showRecipe(@PathVariable("id") Long id, Model model,
                             @AuthenticationPrincipal UserDetailsImpl userDetails) {
        RecipeDto recipe = recipeService.getRecipeById(id);
        model.addAttribute("recipe", recipe);
        return "recipe";
    }
}
