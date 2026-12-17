package com.example.quickyummy;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.util.List;

public class RecipeDetailActivity extends AppCompatActivity {

    private FavoritesManager favoritesManager;
    private Recipe recipe;
    private ExtendedFloatingActionButton favoriteFab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        favoritesManager = new FavoritesManager(this);
        recipe = (Recipe) getIntent().getSerializableExtra("recipe");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        ImageView imageView = findViewById(R.id.detailImageView);
        TextView titleTextView = findViewById(R.id.detailTitleTextView);
        TextView categoryTextView = findViewById(R.id.detailCategoryTextView);
        TextView prepTimeTextView = findViewById(R.id.detailPrepTimeTextView);
        TextView cookTimeTextView = findViewById(R.id.detailCookTimeTextView);
        TextView servingsTextView = findViewById(R.id.detailServingsTextView);
        TextView difficultyTextView = findViewById(R.id.detailDifficultyTextView);
        TextView descriptionTextView = findViewById(R.id.detailDescriptionTextView);
        TextView ingredientsTextView = findViewById(R.id.detailIngredientsTextView);
        TextView stepsTextView = findViewById(R.id.detailStepsTextView);
        favoriteFab = findViewById(R.id.favoriteFab);

        if (recipe != null) {
            imageView.setImageResource(recipe.getImageResId());
            titleTextView.setText(recipe.getTitle());
            categoryTextView.setText(recipe.getCategory());
            prepTimeTextView.setText(recipe.getPrepTime());
            cookTimeTextView.setText(recipe.getCookTime());
            servingsTextView.setText(recipe.getServings() + " pers.");
            difficultyTextView.setText(recipe.getDifficulty());
            descriptionTextView.setText(recipe.getDescription());

            StringBuilder ingredientsBuilder = new StringBuilder();
            for (String ing : recipe.getIngredients()) {
                ingredientsBuilder.append("• ").append(ing).append("\n");
            }
            ingredientsTextView.setText(ingredientsBuilder.toString().trim());

            StringBuilder stepsBuilder = new StringBuilder();
            List<String> steps = recipe.getSteps();
            for (int i = 0; i < steps.size(); i++) {
                stepsBuilder.append((i + 1)).append(". ").append(steps.get(i)).append("\n\n");
            }
            stepsTextView.setText(stepsBuilder.toString().trim());

            updateFavoriteFabState();

            favoriteFab.setOnClickListener(v -> {
                favoritesManager.toggleFavorite(recipe.getId());
                updateFavoriteFabState();
            });
        }
    }

    private void updateFavoriteFabState() {
        if (recipe != null && favoritesManager.isFavorite(recipe.getId())) {
            favoriteFab.setText("Retirer des favoris");
            favoriteFab.setIconResource(android.R.drawable.btn_star_big_on);
        } else {
            favoriteFab.setText("Ajouter aux favoris");
            favoriteFab.setIconResource(android.R.drawable.btn_star_big_off);
        }
    }
}
