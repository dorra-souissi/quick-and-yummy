package com.example.quickyummy;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        MaterialButton nextButton = findViewById(R.id.nextButton);
        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        MaterialButton createRecipeButton = findViewById(R.id.createRecipeButton);
        createRecipeButton.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, CreateRecipeActivity.class);
            startActivity(intent);
        });

        MaterialButton viewMyRecipesButton = findViewById(R.id.viewMyRecipesButton);
        viewMyRecipesButton.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, MyRecipesActivity.class);
            startActivity(intent);
        });
    }
}
