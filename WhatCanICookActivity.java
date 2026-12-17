package com.example.quickyummy;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class WhatCanICookActivity extends AppCompatActivity {

    private List<Recipe> allRecipes;
    private List<Recipe> matchingRecipes;
    private RecipeAdapter adapter;
    private ChipGroup chipGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_what_can_i_cook);

        Toolbar toolbar = findViewById(R.id.whatToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        allRecipes = RecipeRepository.getAllRecipes();
        matchingRecipes = new ArrayList<>();

        chipGroup = findViewById(R.id.ingredientChipGroup);
        RecyclerView recyclerView = findViewById(R.id.whatRecyclerView);
        Button searchButton = findViewById(R.id.searchRecipesButton);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecipeAdapter(this, matchingRecipes);
        recyclerView.setAdapter(adapter);

        searchButton.setOnClickListener(v -> findMatchingRecipes());
    }

    private void findMatchingRecipes() {
        List<String> selectedIngredients = new ArrayList<>();
        for (int i = 0; i < chipGroup.getChildCount(); i++) {
            Chip chip = (Chip) chipGroup.getChildAt(i);
            if (chip.isChecked()) {
                selectedIngredients.add(chip.getText().toString().toLowerCase());
            }
        }

        matchingRecipes.clear();
        if (!selectedIngredients.isEmpty()) {
            for (Recipe r : allRecipes) {
                boolean matches = false;
                for (String recipeIng : r.getIngredients()) {
                    String lowerIng = recipeIng.toLowerCase();
                    for (String sel : selectedIngredients) {
                        if (lowerIng.contains(sel)) {
                            matches = true;
                            break;
                        }
                    }
                    if (matches) break;
                }
                if (matches) {
                    matchingRecipes.add(r);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
