package com.example.quickyummy;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FavoritesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView emptyTextView;
    private FavoritesManager favoritesManager;
    private RecipeAdapter adapter;
    private List<Recipe> favoriteRecipes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        Toolbar toolbar = findViewById(R.id.favoritesToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        favoritesManager = new FavoritesManager(this);
        recyclerView = findViewById(R.id.favoritesRecyclerView);
        emptyTextView = findViewById(R.id.emptyFavoritesTextView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadFavorites();
    }

    private void loadFavorites() {
        Set<String> favIds = favoritesManager.getFavoriteIds();
        List<Recipe> allRecipes = RecipeRepository.getAllRecipes();
        favoriteRecipes = new ArrayList<>();

        for (Recipe r : allRecipes) {
            if (favIds.contains(r.getId())) {
                favoriteRecipes.add(r);
            }
        }

        if (favoriteRecipes.isEmpty()) {
            emptyTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            adapter = new RecipeAdapter(this, favoriteRecipes);
            adapter.setOnFavoriteChangeListener(this::loadFavorites);
            recyclerView.setAdapter(adapter);
        }
    }
}
