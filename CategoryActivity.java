package com.example.quickyummy;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        String categoryName = getIntent().getStringExtra("category_name");
        if (categoryName == null) categoryName = "Recettes";

        Toolbar toolbar = findViewById(R.id.categoryToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(categoryName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.categoryRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Recipe> allRecipes = RecipeRepository.getAllRecipes();
        List<Recipe> filteredList = new ArrayList<>();

        for (Recipe r : allRecipes) {
            if (categoryName.equals("Fast & Easy")) {
                if (r.isFast()) filteredList.add(r);
            } else {
                if (r.getCategory().equalsIgnoreCase(categoryName)) {
                    filteredList.add(r);
                }
            }
        }

        RecipeAdapter adapter = new RecipeAdapter(this, filteredList);
        recyclerView.setAdapter(adapter);
    }
}
