package model;

import java.util.ArrayList;
import java.util.List;

public class ShoppingList {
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
}
