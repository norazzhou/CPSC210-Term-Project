package model;

import java.util.List;

public class ShoppingList {
    private List<Ingredient> items;

    //EFFECTS: constructs an empty shopping list
    public ShoppingList() {
        // stub
    }

    //MODIFIES: this
    //EFFECTS: adds ingredient to shopping list if not already present
    public void addItem(Ingredient ingredient) {
        // stub
    }
    
    //MODIFIES: this
    //EFFECTS: removes ingredient from shopping list if present
    public void removeItem(Ingredient ingredient) {
        // stub
    }

    //EFFECTS: returns list of all ingredients in the shopping list
    public List<Ingredient> getItems() {
        return null; // stub
    }

    //MODIFIES: this
    //EFFECTS: clears all ingredients in the shopping list
    public void clearList() {
        // stub
    }
}
