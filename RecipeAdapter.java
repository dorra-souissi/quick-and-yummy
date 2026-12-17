package com.example.quickyummy;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    private final Context context;
    private final List<Recipe> recipeList;
    private final FavoritesManager favoritesManager;
    private OnFavoriteChangeListener onFavoriteChangeListener;

    public interface OnFavoriteChangeListener {
        void onFavoriteChanged();
    }

    public void setOnFavoriteChangeListener(OnFavoriteChangeListener listener) {
        this.onFavoriteChangeListener = listener;
    }

    public RecipeAdapter(Context context, List<Recipe> recipeList) {
        this.context = context;
        this.recipeList = recipeList;
        this.favoritesManager = new FavoritesManager(context);
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);
        holder.titleTextView.setText(recipe.getTitle());
        holder.categoryTextView.setText(recipe.getCategory());
        holder.timeTextView.setText(recipe.getPrepTime() + " + " + recipe.getCookTime());
        holder.difficultyTextView.setText(recipe.getDifficulty());
        holder.imageView.setImageResource(recipe.getImageResId());

        boolean isFav = favoritesManager.isFavorite(recipe.getId());
        updateFavoriteIcon(holder.favoriteImageView, isFav);

        holder.favoriteImageView.setOnClickListener(v -> {
            favoritesManager.toggleFavorite(recipe.getId());
            boolean newState = favoritesManager.isFavorite(recipe.getId());
            updateFavoriteIcon(holder.favoriteImageView, newState);
            if (onFavoriteChangeListener != null) {
                onFavoriteChangeListener.onFavoriteChanged();
            }
        });

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, RecipeDetailActivity.class);
            intent.putExtra("recipe", recipe);
            context.startActivity(intent);
        });
    }

    private void updateFavoriteIcon(ImageView imageView, boolean isFavorite) {
        if (isFavorite) {
            imageView.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            imageView.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class RecipeViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView, favoriteImageView;
        TextView titleTextView, categoryTextView, timeTextView, difficultyTextView;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.recipeImageView);
            favoriteImageView = itemView.findViewById(R.id.favoriteImageView);
            titleTextView = itemView.findViewById(R.id.recipeTitleTextView);
            categoryTextView = itemView.findViewById(R.id.recipeCategoryTextView);
            timeTextView = itemView.findViewById(R.id.recipeTimeTextView);
            difficultyTextView = itemView.findViewById(R.id.recipeDifficultyTextView);
        }
    }
}
