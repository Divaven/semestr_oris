package ru.itis.healtrecept.Service.Impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.itis.healtrecept.DTO.RecipeDto;
import ru.itis.healtrecept.Entity.Recipes;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Repository.RecipesRepository;
import ru.itis.healtrecept.Repository.UserRepository;
import ru.itis.healtrecept.Service.RecipeService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final UserRepository userRepository;
    private final RecipesRepository recipesRepository;

    @Value("${recipes.api.url}")
    private String apiUrl;

    @Value("${recipes.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<RecipeDto> searchRecipes(String query) throws IOException {

        String url = apiUrl
                + "?query=" + query
                + "&addRecipeInformation=true"
                + "&number=10"
                + "&apiKey=" + apiKey;

        String response = restTemplate.getForObject(url, String.class);
        JsonNode root = objectMapper.readTree(response);
        JsonNode results = root.path("results");

        List<RecipeDto> list = new ArrayList<>();
        for (JsonNode node : results) {
            RecipeDto dto = RecipeDto.builder()
                    .id(node.path("id").asLong())
                    .title(node.path("title").asText())
                    .image(node.path("image").asText())
                    .description(node.path("description").asText())
                    .instructions(node.path("instructions").asText(""))
                    .ingredients(extractIngredients(node.path("extendedIngredients")))
                    .build();
            list.add(dto);
        }
        return list;
    }

    private List<String> extractIngredients(JsonNode ingredientsNode) {
        List<String> ingredients = new ArrayList<>();
        for (JsonNode ing : ingredientsNode) {
            String name = ing.path("original").asText();
            ingredients.add(name);
        }
        return ingredients;
    }

    @Override
    @Transactional
    public void saveFavoriteRecipe(RecipeDto recipeDto, String userEmail) {
        Users user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userEmail));

        Optional<Recipes> existing = user.getFavoriteRecipes().stream()
                .filter(r -> r.getApiId().equals(recipeDto.getId()))
                .findFirst();

        if (existing.isPresent()) {
            return;
        }

        Recipes entity = Recipes.builder()
                .apiId(recipeDto.getId())
                .title(recipeDto.getTitle())
                .description(recipeDto.getDescription())
                .instructions(recipeDto.getInstructions())
                .imageUrl(recipeDto.getImage())
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        recipesRepository.save(entity);
    }

    @Override
    public List<Recipes> getUserFavorites(String userEmail) {
        Users user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userEmail));
        return user.getFavoriteRecipes();
    }
}
