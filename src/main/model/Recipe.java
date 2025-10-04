package model;

import java.util.List;

public class Recipe {
    private String name;
    private String cuisineType;
    private List<Ingredient> ingredients;

    //EFFECTS: constructs a recipe object
    public Recipe(String name, String cuisineType, List<Ingredient> ingredients) {
        // stub
    }

    //EFFECTS: return a recipe's name
    public String getName() {
        return null; // stub
    }

    //EFFECTS: return a recipe's cuisinetype
    public String getCuisineType() {
        return null; // stub
    }

    //EFFECTS: return a recipe's ingredients
    public List<Ingredient> getIngredients() {
        return null; // stub
    }

    //MODIFIES: this
    //EFFECTS: adds the given ingredient to the recipe
    public void addIngredient(Ingredient ingredient) {
        // stub
    }

    //MODIFIES: this
    //EFFECTS: removes the given ingredient from the recipe
    public void removeIngredient(Ingredient ingredient) {
        // stub
    }
}
