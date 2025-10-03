package ru.itis.healtrecept.Service;

import ru.itis.healtrecept.Entity.Recipes;
import ru.itis.healtrecept.Entity.Users;

import java.util.List;

public interface FavoriteService {

    void addToFavorite(Users user, Recipes recipe);
    void removeFromFavorite(Users user, Recipes recipe);
    boolean isFavorite(Users user, Recipes recipe);
    List<Recipes> getFavorites(Users user);
}
