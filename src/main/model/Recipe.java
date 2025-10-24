package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class Recipe implements Writable {
    private String title;
    private String cuisineType;
    private List<Ingredient> ingredients;

    // EFFECTS: constructs a recipe object
    public Recipe(String title, String cuisineType, List<Ingredient> ingredients) {
        this.title = title;
        this.cuisineType = cuisineType;
        this.ingredients = new ArrayList<>(ingredients);
    }

    // EFFECTS: returns a recipe's title
    public String getTitle() {
        return title;
    }

    // EFFECTS: returns a recipe's cuisine type
    public String getCuisineType() {
        return cuisineType;
    }

    // EFFECTS: returns a recipe's ingredients
    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    // EFFECTS: returns true if this recipe matches at least one ingredient from user's available list
    public boolean matchesAny(List<String> availableIngredients) {
        for (Ingredient ing : ingredients) {
            String ingredientName = ing.getName().trim();
            for (String available : availableIngredients) {
                if (ingredientName.equals(available.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("title", title);
        json.put("cuisineType", cuisineType);
        JSONArray ingredientArray = new JSONArray();
        for (Ingredient ing : ingredients) {
            ingredientArray.put(ing.toJson());
        }
        json.put("ingredients", ingredientArray);
        return json;
    }
}