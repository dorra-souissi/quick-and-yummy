package com.example.quickyummy;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecipeDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "quick_yummy_custom.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_RECIPES = "custom_recipes";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_PREP_TIME = "prep_time";
    private static final String COLUMN_COOK_TIME = "cook_time";
    private static final String COLUMN_SERVINGS = "servings";
    private static final String COLUMN_DIFFICULTY = "difficulty";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_INGREDIENTS = "ingredients";
    private static final String COLUMN_STEPS = "steps";
    private static final String COLUMN_IMAGE_URI = "image_uri";

    public RecipeDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_RECIPES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITLE + " TEXT, " +
                COLUMN_CATEGORY + " TEXT, " +
                COLUMN_PREP_TIME + " TEXT, " +
                COLUMN_COOK_TIME + " TEXT, " +
                COLUMN_SERVINGS + " INTEGER, " +
                COLUMN_DIFFICULTY + " TEXT, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_INGREDIENTS + " TEXT, " +
                COLUMN_STEPS + " TEXT, " +
                COLUMN_IMAGE_URI + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
        onCreate(db);
    }

    public void addRecipe(Recipe recipe, String imageUri) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, recipe.getTitle());
        values.put(COLUMN_CATEGORY, recipe.getCategory());
        values.put(COLUMN_PREP_TIME, recipe.getPrepTime());
        values.put(COLUMN_COOK_TIME, recipe.getCookTime());
        values.put(COLUMN_SERVINGS, recipe.getServings());
        values.put(COLUMN_DIFFICULTY, recipe.getDifficulty());
        values.put(COLUMN_DESCRIPTION, recipe.getDescription());
        values.put(COLUMN_INGREDIENTS, String.join("\n", recipe.getIngredients()));
        values.put(COLUMN_STEPS, String.join("\n", recipe.getSteps()));
        values.put(COLUMN_IMAGE_URI, imageUri);

        db.insert(TABLE_RECIPES, null, values);
        db.close();
    }

    public List<Recipe> getAllCustomRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_RECIPES, null);

        if (cursor.moveToFirst()) {
            do {
                String id = "custom_" + cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String prepTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PREP_TIME));
                String cookTime = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COOK_TIME));
                int servings = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVINGS));
                String difficulty = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String ingredientsStr = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INGREDIENTS));
                String stepsStr = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STEPS));

                List<String> ingredients = Arrays.asList(ingredientsStr.split("\n"));
                List<String> steps = Arrays.asList(stepsStr.split("\n"));

                Recipe recipe = new Recipe(
                        id, title, category, prepTime, cookTime, servings, difficulty,
                        description, ingredients, steps, android.R.drawable.ic_menu_gallery,
                        false, false
                );
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return recipes;
    }

    public void deleteRecipe(String recipeId) {
        if (recipeId.startsWith("custom_")) {
            long id = Long.parseLong(recipeId.replace("custom_", ""));
            SQLiteDatabase db = this.getWritableDatabase();
            db.delete(TABLE_RECIPES, COLUMN_ID + " = ?", new String[]{Long.toString(id)});
            db.close();
        }
    }
}
