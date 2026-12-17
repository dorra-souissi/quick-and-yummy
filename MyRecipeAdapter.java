package com.example.quickyummy;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyRecipeAdapter extends RecyclerView.Adapter<MyRecipeAdapter.MyRecipeViewHolder> {

    private final Context context;
    private final List<Recipe> recipeList;
    private final RecipeDatabaseHelper dbHelper;
    private final Runnable onDeleteListener;

    public MyRecipeAdapter(Context context, List<Recipe> recipeList, Runnable onDeleteListener) {
        this.context = context;
        this.recipeList = recipeList;
        this.dbHelper = new RecipeDatabaseHelper(context);
        this.onDeleteListener = onDeleteListener;
    }

    @NonNull
    @Override
    public MyRecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_my_recipe, parent, false);
        return new MyRecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyRecipeViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);
        holder.titleTextView.setText(recipe.getTitle());
        holder.categoryTextView.setText(recipe.getCategory());
        holder.timeTextView.setText(recipe.getPrepTime() + " + " + recipe.getCookTime());
        holder.difficultyTextView.setText(recipe.getDifficulty());
        holder.imageView.setImageResource(recipe.getImageResId());

        holder.deleteImageView.setOnClickListener(v -> {
            dbHelper.deleteRecipe(recipe.getId());
            recipeList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, recipeList.size());
            Toast.makeText(context, "Recette supprimée", Toast.LENGTH_SHORT).show();
            if (onDeleteListener != null) {
                onDeleteListener.run();
            }
        });

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, RecipeDetailActivity.class);
            intent.putExtra("recipe", recipe);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class MyRecipeViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView, deleteImageView;
        TextView titleTextView, categoryTextView, timeTextView, difficultyTextView;

        public MyRecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.recipeImageView);
            deleteImageView = itemView.findViewById(R.id.deleteImageView);
            titleTextView = itemView.findViewById(R.id.recipeTitleTextView);
            categoryTextView = itemView.findViewById(R.id.recipeCategoryTextView);
            timeTextView = itemView.findViewById(R.id.recipeTimeTextView);
            difficultyTextView = itemView.findViewById(R.id.recipeDifficultyTextView);
        }
    }
}
