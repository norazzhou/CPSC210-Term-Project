package model;

import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private String name;
    private String cuisineType;
    private List<Ingredient> ingredients;

    //EFFECTS: constructs a recipe object
    public Recipe(String name, String cuisineType, List<Ingredient> ingredients) {
        this.name = name;
        this.cuisineType = cuisineType;
        this.ingredients = new ArrayList<>(ingredients);
    }

    //EFFECTS: returns a recipe's name
    public String getName() {
        return name;
    }

    //EFFECTS: returns a recipe's cuisinetype
    public String getCuisineType() {
        return cuisineType;
    }

    //EFFECTS: returns a recipe's ingredients
    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    // EFFECTS: returns true if this recipe matches at least one ingredient from user's available list
    public boolean matchesAny(List<String> availableIngredients) {
        for(Ingredient ing: ingredients) {
            for(String available: availableIngredients) {
                if(ing.equalsSameName(available)) {
                    return true;
                }
            }
        }
        return false;
    }

    // EFFECTS: returns list of missing ingredients which are not in availableIngredients
    public List<String> getMissingIngredients(List<String> avaliableIngredients) {
        List<String> missing = new ArrayList<>();
        for(Ingredient ing: ingredients) {
            boolean found = false;
            for(String available: avaliableIngredients) {
                if (ing.equalsSameName(available)) {
                    found = true;
                    break;
                }
            }
            if(!found) {
                missing.add(ing.getName());
            }
        }
        return missing;
    }
}