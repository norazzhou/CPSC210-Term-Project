package persistence;

import model.Ingredient;
import model.Recipe;
import model.UserData;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads user data from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads user data from file and returns it;
    // throws IOException if an error occurs reading data from file
    public UserData read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseUserData(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses user data from JSON object and returns it
    private UserData parseUserData(JSONObject jsonObject) {
        UserData userData = new UserData();

        JSONObject recipeListJson = jsonObject.getJSONObject("recipeList");
        addRecipeList(userData, recipeListJson);

        JSONObject shoppingListJson = jsonObject.getJSONObject("shoppingList");
        addShoppingItems(userData, shoppingListJson);

        return userData;
    }
    
    // MODIFIES: rl
    // EFFECTS: parses recipe list from JSON object and adds them to user data
    private void addRecipeList(UserData ud, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("recipes");
        for (Object json : jsonArray) {
            JSONObject nextRecipe = (JSONObject) json;
            addRecipe(ud, nextRecipe);
        }
    }
    
    // MODIFIES: rl
    // EFFECTS: parses recipe from JSON object and adds it to user data
    private void addRecipe(UserData ud, JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        String cuisineType = jsonObject.getString("cuisineType");
        
        JSONArray ingredientsArray = jsonObject.getJSONArray("ingredients");
        List<Ingredient> ingredients = new ArrayList<>();
        
        for (Object ing : ingredientsArray) {
            JSONObject ingObj = (JSONObject) ing;
            String name = ingObj.getString("name");
            ingredients.add(new Ingredient(name));
        }
        
        Recipe recipe = new Recipe(title, cuisineType, ingredients);
        ud.getRecipeList().addNewRecipe(recipe);
    }
    
    // MODIFIES: sl
    // EFFECTS: parses shopping list from JSON object and adds it to user data
    private void addShoppingItems(UserData ud, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("shoppingList");
        for (Object o : jsonArray) {
            ud.getShoppingList().addIngredientToBuy((String) o);
        }
    }
}