package ru.itis.healtrecept.Service;

import ru.itis.healtrecept.DTO.RecipeDto;

import java.io.IOException;
import java.util.List;

public interface RecipeService {

    List<RecipeDto> searchRecipes(String query) throws IOException;

    void saveFavoriteRecipe(RecipeDto recipeDto, String userEmail);

    List<ru.itis.healtrecept.Entity.Recipes> getUserFavorites(String userEmail);

    RecipeDto getRecipeById(Long id);
}
