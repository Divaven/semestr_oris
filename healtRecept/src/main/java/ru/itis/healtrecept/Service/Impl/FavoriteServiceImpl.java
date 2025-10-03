package ru.itis.healtrecept.Service.Impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.healtrecept.Entity.Recipes;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Repository.RecipesRepository;
import ru.itis.healtrecept.Repository.UserRepository;
import ru.itis.healtrecept.Service.FavoriteService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final UserRepository userRepository;
    private final RecipesRepository recipesRepository;

    @Override
    @Transactional
    public void addToFavorite(Users user, Recipes recipe) {
        if (!user.getFavoriteRecipes().contains(recipe)) {
            user.getFavoriteRecipes().add(recipe);
            userRepository.save(user);
        }
    }

    @Override
    @Transactional
    public void removeFromFavorite(Users user, Recipes recipe) {
        if (user.getFavoriteRecipes().contains(recipe)) {
            user.getFavoriteRecipes().remove(recipe);
            userRepository.save(user);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isFavorite(Users user, Recipes recipe) {
        return user.getFavoriteRecipes().contains(recipe);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Recipes> getFavorites(Users user) {
        return user.getFavoriteRecipes();
    }
}
