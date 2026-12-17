package com.example.quickyummy;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavoritesManager {
    private static final String PREF_NAME = "QuickYummyFavorites";
    private static final String KEY_FAVORITES = "favorite_recipe_ids";

    private final SharedPreferences prefs;

    public FavoritesManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isFavorite(String recipeId) {
        Set<String> favorites = prefs.getStringSet(KEY_FAVORITES, new HashSet<>());
        return favorites.contains(recipeId);
    }

    public void toggleFavorite(String recipeId) {
        Set<String> favorites = new HashSet<>(prefs.getStringSet(KEY_FAVORITES, new HashSet<>()));
        if (favorites.contains(recipeId)) {
            favorites.remove(recipeId);
        } else {
            favorites.add(recipeId);
        }
        prefs.edit().putStringSet(KEY_FAVORITES, favorites).apply();
    }

    public Set<String> getFavoriteIds() {
        return prefs.getStringSet(KEY_FAVORITES, new HashSet<>());
    }
}
