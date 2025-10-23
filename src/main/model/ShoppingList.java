package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

public class ShoppingList implements Writable {
    private List<String> ingredientsToBuy;

    // EFFECTS: constructs an empty shopping list
    public ShoppingList() {
        this.ingredientsToBuy = new ArrayList<>();
    }

    // EFFECTS: returns list of all ingredients in the shopping list
    public List<String> getIngredientsInShoppingList() {
        return ingredientsToBuy;
    }

    // MODIFIES: this
    // EFFECTS: adds ingredient to shopping list if not already present
    public void addIngredientToBuy(String ingredient) {
        if (!ingredientsToBuy.contains(ingredient)) {
            ingredientsToBuy.add(ingredient);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds all missing ingredients for the selected recipes
    public void addMissingIngredients(List<Recipe> selectedRecipes, List<String> availableIngredients,
                                      RecipeList recipes) {
        for (Recipe recipe : selectedRecipes) {
            List<String> missing = recipes.getMissingIngredients(recipe, availableIngredients);
            for (String ingredient : missing) {
                addIngredientToBuy(ingredient);
            }
        }
    }

    public void removeIngredient(String ingredient) {
        ingredientsToBuy.remove(ingredient);
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (String ingredient : ingredientsToBuy) {
            jsonArray.put(ingredient);
        }
        json.put("shoppingList", jsonArray);
        return json;
    }
}
