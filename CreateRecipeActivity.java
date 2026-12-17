package com.example.quickyummy;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Arrays;
import java.util.List;

public class CreateRecipeActivity extends AppCompatActivity {

    private ImageView selectedImageView;
    private TextInputEditText titleEditText, descriptionEditText, prepTimeEditText, cookTimeEditText, servingsEditText, ingredientsEditText, stepsEditText;
    private String imageUriStr = "";
    private RecipeDatabaseHelper dbHelper;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    if (imageUri != null) {
                        imageUriStr = imageUri.toString();
                        selectedImageView.setImageURI(imageUri);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_recipe);

        dbHelper = new RecipeDatabaseHelper(this);

        Toolbar toolbar = findViewById(R.id.createToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        selectedImageView = findViewById(R.id.selectedImageView);
        titleEditText = findViewById(R.id.titleEditText);
        descriptionEditText = findViewById(R.id.descriptionEditText);
        prepTimeEditText = findViewById(R.id.prepTimeEditText);
        cookTimeEditText = findViewById(R.id.cookTimeEditText);
        servingsEditText = findViewById(R.id.servingsEditText);
        ingredientsEditText = findViewById(R.id.ingredientsEditText);
        stepsEditText = findViewById(R.id.stepsEditText);

        findViewById(R.id.imagePickerCard).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            imagePickerLauncher.launch(intent);
        });

        MaterialButton saveButton = findViewById(R.id.saveRecipeButton);
        saveButton.setOnClickListener(v -> saveRecipe());
    }

    private void saveRecipe() {
        String title = titleEditText.getText() != null ? titleEditText.getText().toString().trim() : "";
        String description = descriptionEditText.getText() != null ? descriptionEditText.getText().toString().trim() : "";
        String rawPrepTime = prepTimeEditText.getText() != null ? prepTimeEditText.getText().toString().trim() : "";
        String rawCookTime = cookTimeEditText.getText() != null ? cookTimeEditText.getText().toString().trim() : "";
        String servingsStr = servingsEditText.getText() != null ? servingsEditText.getText().toString().trim() : "";
        String ingredientsStr = ingredientsEditText.getText() != null ? ingredientsEditText.getText().toString().trim() : "";
        String stepsStr = stepsEditText.getText() != null ? stepsEditText.getText().toString().trim() : "";

        if (title.isEmpty() || description.isEmpty() || ingredientsStr.isEmpty() || stepsStr.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir les champs obligatoires", Toast.LENGTH_SHORT).show();
            return;
        }

        int servings;
        try {
            servings = servingsStr.isEmpty() ? 4 : Integer.parseInt(servingsStr);
        } catch (NumberFormatException e) {
            servings = 4;
        }

        String prepTime = rawPrepTime.isEmpty() ? "10 min" : rawPrepTime;
        String cookTime = rawCookTime.isEmpty() ? "15 min" : rawCookTime;

        List<String> ingredients = Arrays.asList(ingredientsStr.split("\n"));
        List<String> steps = Arrays.asList(stepsStr.split("\n"));

        Recipe recipe = new Recipe(
                "temp", title, "Mes recettes", prepTime, cookTime, servings, "Facile",
                description, ingredients, steps, android.R.drawable.ic_menu_gallery,
                false, false
        );

        dbHelper.addRecipe(recipe, imageUriStr);
        Toast.makeText(this, "Recette enregistrée avec succès !", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(CreateRecipeActivity.this, MyRecipesActivity.class);
        startActivity(intent);
        finish();
    }
}
