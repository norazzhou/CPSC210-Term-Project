package model;

import java.util.ArrayList;
import java.util.List;

public class RecipeList {
    private List<Recipe> recipes;

    //EFFECTS: constructs an empty recipe list
    public RecipeList() {
        recipes = new ArrayList<>();
    }

    //MODIFIES: this
    //EFFECTS: adds a recipe to the recipe list
    public void addNewRecipe(Recipe recipe) {
        recipes.add(recipe); 
    }

    //MODIFIES: this
    //EFFECTS: removes a recipe from the recipe list
    public void removeRecipe(Recipe recipe) {
        recipes.remove(recipe);
    }

    // EFFECTS: returns a list of recipes that contain at least one of the user's available ingredients
    //          and match the given cuisine type if specified
    public List<Recipe> findMatchingRecipes(List<String> availableIngredients, String cuisineType) {
        List<Recipe> matching = new ArrayList<>();

        for (Recipe r : recipes) {
            boolean cuisineMatches = (cuisineType == "" || r.getCuisineType().equals(cuisineType));

            if (cuisineMatches && r.matchesAny(availableIngredients)) {
                matching.add(r);
            }
        }
        return matching;
    }

    // EFFECTS: returns list of ingredient names that are in the given recipe
    //          but not in the list of available ingredients
    public List<String> getMissingIngredients(Recipe recipe, List<String> availableIngredients) {
        List<String> missing = new ArrayList<>();
        for (Ingredient ing : recipe.getIngredients()) {
            boolean hasIt = false;
            for (String available : availableIngredients) {
                if (ing.equalsSameName(available)) {
                    hasIt = true;
                    break;
                }
            }
            if (!hasIt) {
                missing.add(ing.getName());
            }
        }
        return missing;
    }

    // EFFECTS: returns a list of all recipe names
    public List<String> getAllRecipeNames() {
        List<String> names = new ArrayList<>();
        for (Recipe r : recipes) {
            names.add(r.getName());
        }
        return names;
    }

    //EFFECTS: returns list of all recipes the recipe list
    public List<Recipe> getAllRecipes() {
        return recipes;
    }    
}
