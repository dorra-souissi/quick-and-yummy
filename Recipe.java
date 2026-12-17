package com.example.quickyummy;

import java.io.Serializable;
import java.util.List;

public class Recipe implements Serializable {
    private String id;
    private String title;
    private String category;
    private String prepTime;
    private String cookTime;
    private int servings;
    private String difficulty; // "Facile", "Moyenne", "Difficile"
    private String description;
    private List<String> ingredients;
    private List<String> steps;
    private int imageResId; // Drawable resource ID
    private boolean isPopular;
    private boolean isFast; // <= 15 minutes total

    public Recipe(String id, String title, String category, String prepTime, String cookTime,
                  int servings, String difficulty, String description,
                  List<String> ingredients, List<String> steps, int imageResId,
                  boolean isPopular, boolean isFast) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.prepTime = prepTime;
        this.cookTime = cookTime;
        this.servings = servings;
        this.difficulty = difficulty;
        this.description = description;
        this.ingredients = ingredients;
        this.steps = steps;
        this.imageResId = imageResId;
        this.isPopular = isPopular;
        this.isFast = isFast;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getPrepTime() { return prepTime; }
    public String getCookTime() { return cookTime; }
    public int getServings() { return servings; }
    public String getDifficulty() { return difficulty; }
    public String getDescription() { return description; }
    public List<String> getIngredients() { return ingredients; }
    public List<String> getSteps() { return steps; }
    public int getImageResId() { return imageResId; }
    public boolean isPopular() { return isPopular; }
    public boolean isFast() { return isFast; }
}
