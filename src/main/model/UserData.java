package model;

import org.json.JSONObject;
import persistence.Writable;


// Represents all the data of a user: recipe list and shopping list
public class UserData implements Writable {
    private RecipeList recipeList;
    private ShoppingList shoppingList;

    // EFFECTS: constructs user data with empty recipe list and empty shopping list
    public UserData() {
        this.recipeList = new RecipeList();
        this.shoppingList = new ShoppingList();
    }

    // EFFECTS: returns recipe list in this user data
    public RecipeList getRecipeList() {
        return recipeList;
    }

    // EFFECTS: returns shopping list in this user data
    public ShoppingList getShoppingList() {
        return shoppingList;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("recipeList", recipeList.toJson());
        json.put("shoppingList", shoppingList.toJson());

        return json;
    }
}
