package model;

import org.json.JSONObject;

import persistence.Writable;

public class Ingredient implements Writable {
    private String name;

    // EFFECTS: constructs an ingredient object
    public Ingredient(String name) {
        this.name = name;
    }

    // EFFECTS: return an ingredient's name
    public String  getName() {
        return name;
    }

    // EFFECTS: returns true if this ingredient has the same name as the submitted ingredient
    public boolean equalsSameName(String submittedIngredient) {
        if (name.equals(submittedIngredient)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }
}
