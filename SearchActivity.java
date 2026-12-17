package com.example.quickyummy;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private List<Recipe> allRecipes;
    private List<Recipe> displayedRecipes;
    private RecipeAdapter adapter;
    private EditText searchEditText;
    private String currentQuery = "";
    private String currentCategory = "Tous";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        Toolbar toolbar = findViewById(R.id.searchToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        allRecipes = RecipeRepository.getAllRecipes();
        displayedRecipes = new ArrayList<>(allRecipes);

        searchEditText = findViewById(R.id.searchEditText);
        ChipGroup chipGroup = findViewById(R.id.filterChipGroup);
        RecyclerView recyclerView = findViewById(R.id.searchRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecipeAdapter(this, displayedRecipes);
        recyclerView.setAdapter(adapter);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s.toString().trim();
                filterRecipes();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        chipGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.chipAll) currentCategory = "Tous";
            else if (checkedId == R.id.chipSweet) currentCategory = "Snacks sucrés";
            else if (checkedId == R.id.chipSalty) currentCategory = "Snacks salés";
            else if (checkedId == R.id.chipSalads) currentCategory = "Salades";
            else if (checkedId == R.id.chipHealthy) currentCategory = "Healthy";
            else if (checkedId == R.id.chipFast) currentCategory = "Fast & Easy";
            filterRecipes();
        });
    }

    private void filterRecipes() {
        displayedRecipes.clear();
        for (Recipe r : allRecipes) {
            boolean matchesQuery = r.getTitle().toLowerCase().contains(currentQuery.toLowerCase()) ||
                    r.getDescription().toLowerCase().contains(currentQuery.toLowerCase());

            boolean matchesCategory = true;
            if (!currentCategory.equals("Tous")) {
                if (currentCategory.equals("Fast & Easy")) {
                    matchesCategory = r.isFast();
                } else {
                    matchesCategory = r.getCategory().equalsIgnoreCase(currentCategory);
                }
            }

            if (matchesQuery && matchesCategory) {
                displayedRecipes.add(r);
            }
        }
        adapter.notifyDataSetChanged();
    }
}
