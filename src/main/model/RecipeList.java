package model;

import java.util.List;

public class RecipeList {
    private List<Recipe> recipes;

    //EFFECTS: constructs an empty recipe list
    public RecipeList() {
        // stub
    }

    //MODIFIES: this
    //EFFECTS: adda a recipe to the recipe list
    public void addNewRecipe(Recipe recipe) {
        // stub 
    }

    //MODIFIES: this
    //EFFECTS: removes a recipe from the recipe list
    public void removeRecipe(Recipe recipe) {
        // stub 
    }

    //EFFECTS: returns list of all recipes the recipe list
    public List<Recipe> getAllRecipes() {
        return null; // stub 
    }

    //EFFECTS: returns list of recipes that match given cuisine type
    public List<Recipe> filterByCuisine(String cuisineType) {
        return null; // stub
    }
    
}
