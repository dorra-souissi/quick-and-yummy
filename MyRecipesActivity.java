package com.example.quickyummy;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyRecipesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView emptyTextView;
    private RecipeDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_recipes);

        Toolbar toolbar = findViewById(R.id.myRecipesToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        dbHelper = new RecipeDatabaseHelper(this);
        recyclerView = findViewById(R.id.myRecipesRecyclerView);
        emptyTextView = findViewById(R.id.emptyMyRecipesTextView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadMyRecipes();
    }

    private void loadMyRecipes() {
        List<Recipe> myRecipes = dbHelper.getAllCustomRecipes();

        if (myRecipes.isEmpty()) {
            emptyTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            MyRecipeAdapter adapter = new MyRecipeAdapter(this, myRecipes, this::loadMyRecipes);
            recyclerView.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMyRecipes();
    }
}
