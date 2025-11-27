package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class RecipeList implements Writable {
    private List<Recipe> recipes;

    // EFFECTS: constructs an empty recipe list
    public RecipeList() {
        recipes = new ArrayList<>();
    }

    // EFFECTS: returns list of all recipes the recipe list
    public List<Recipe> getRecipes() {
        return recipes;
    }    

    // MODIFIES: this
    // EFFECTS: adds a recipe to the recipe list
    public void addNewRecipe(Recipe recipe) {
        recipes.add(recipe); 
        EventLog.getInstance().logEvent(new Event("Added recipe: " + recipe.getTitle()));
    }

    // EFFECTS: returns a list of recipes that contain at least one of the user's available ingredients
    //          and match the given cuisine type if specified
    public List<Recipe> findMatchingRecipes(List<String> availableIngredients, String cuisineType) {
        List<Recipe> matching = new ArrayList<>();
        List<String> normalized = new ArrayList<>();
        for (String s : availableIngredients) {
            normalized.add(s.trim());
        }
        
        for (Recipe r : recipes) {
            boolean cuisineMatches = (cuisineType.isEmpty() || r.getCuisineType().equalsIgnoreCase(cuisineType));
            if (cuisineMatches && r.matchesAny(normalized)) {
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
                }
            }
            if (!hasIt) {
                missing.add(ing.getName());
            }
        }
        return missing;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("recipes", recipesToJson());
        return json;
    }

    // EFFECTS: returns recipes in this recipe list as a JSON array
    private JSONArray recipesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Recipe r : recipes) {
            jsonArray.put(r.toJson());
        }

        return jsonArray;
    }
}
