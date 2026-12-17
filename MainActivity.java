package com.example.quickyummy;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Search Bar Card click -> SearchActivity
        MaterialCardView searchCardView = findViewById(R.id.searchCardView);
        searchCardView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        // Quick Actions
        MaterialButton favoritesButton = findViewById(R.id.favoritesButton);
        favoritesButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });

        MaterialButton whatCanICookButton = findViewById(R.id.whatCanICookButton);
        whatCanICookButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WhatCanICookActivity.class);
            startActivity(intent);
        });

        // Categories Cards
        setupCategoryCard(R.id.catSweetCard, "Snacks sucrés");
        setupCategoryCard(R.id.catSaltyCard, "Snacks salés");
        setupCategoryCard(R.id.catSaladsCard, "Salades");
        setupCategoryCard(R.id.catHealthyCard, "Healthy");
        setupCategoryCard(R.id.catFastCard, "Fast & Easy");

        // Popular Recipes RecyclerView
        RecyclerView popularRecyclerView = findViewById(R.id.popularRecyclerView);
        popularRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Recipe> allRecipes = RecipeRepository.getAllRecipes();
        List<Recipe> popularRecipes = new ArrayList<>();
        for (Recipe r : allRecipes) {
            if (r.isPopular()) {
                popularRecipes.add(r);
            }
        }

        RecipeAdapter adapter = new RecipeAdapter(this, popularRecipes);
        popularRecyclerView.setAdapter(adapter);
    }

    private void setupCategoryCard(int cardId, String categoryName) {
        MaterialCardView card = findViewById(cardId);
        card.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
            intent.putExtra("category_name", categoryName);
            startActivity(intent);
        });
    }
}
