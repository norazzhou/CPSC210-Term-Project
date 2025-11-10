package ui;

import model.Ingredient;
import model.Recipe;
import model.UserData;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// runs the recipe application
public class RecipeApp {
    private static final String JSON_STORE = "./data/userData.json"; 
    private Scanner input;

    private UserData userData;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the recipe application
    public RecipeApp() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        userData = new UserData();
        runRecipeApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input and user command
    private void runRecipeApp() {
        input = new Scanner(System.in);

        System.out.println("Welcome to the Recipe Finder!");
        boolean keepGoing = true;

        while (keepGoing) {
            displayMenu();
            keepGoing = handleCommand(input.nextLine());
        }
        System.out.println("Goodbye!");
    }

    //MODIFIES: this
    // EFFECTS:  processes the given user command by calling the corresponding method;
    //           returns false if the user chooses to quit (option "7"), otherwise return true
    public boolean handleCommand(String c) {
        if (c.equals("1")) {
            addRecipe();
        } else if (c.equals("2")) {
            viewRecipes();
        } else if (c.equals("3")) {
            findRecipesByIngredients();
        } else if (c.equals("4")) {
            viewShoppingList();
        } else if (c.equals("5")) {
            saveUserData();
        } else if (c.equals("6")) {
            loadUserData();
        } else if (c.equals("7")) {
            return false;
        } else {
            System.out.println("Invalid selection. Please try again.");
        }
        return true;
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("1 -> Add a new recipe");
        System.out.println("2 -> View all recipes");
        System.out.println("3 -> Find recipes by available ingredients");
        System.out.println("4 -> View shopping list");
        System.out.println("5 -> Save data");
        System.out.println("6 -> Load data");
        System.out.println("7 -> Quit");
        System.out.print("Enter choice: ");
    }

    // MODIFIES: this
    // EFFECTS: allows user to create a new recipe and add it to recipe list
    private void addRecipe() {
        System.out.print("Enter recipe title: ");
        String title = input.nextLine();

        System.out.print("Enter cuisine type: ");
        String cuisineType = input.nextLine();

        List<Ingredient> ingredients = new ArrayList<>();
        boolean addMore = true;
        while (addMore) {
            System.out.print("Enter an ingredient (or 'done' to finish): ");
            String ingredientName = input.nextLine();
            if (ingredientName.equals("done")) {
                addMore = false;
            } else {
                ingredients.add(new Ingredient(ingredientName));
            }
        }

        Recipe recipe = new Recipe(title, cuisineType, ingredients);
        userData.getRecipeList().addNewRecipe(recipe);
        System.out.println("Recipe added successfully!");
    }

    // EFFECTS: prints all recipe titles in the recipe list
    private void viewRecipes() {
        List<Recipe> recipes = userData.getRecipeList().getRecipes();
        if (recipes.isEmpty()) {
            System.out.println("No recipes in your collection yet.");
        } else {
            System.out.println("Your recipes:");
            for (Recipe r : recipes) {
                System.out.println(" - " + r.getTitle() + " (" + r.getCuisineType() + ")");
                System.out.println("Ingredients:");
                for (Ingredient i : r.getIngredients()) {
                    System.out.println(" + " + i.getName());
                }
            }
        }
    }


    // MODIFIES: this
    // EFFECTS: prompts user for available ingredients and optional cuisine, 
    //          displays matching recipes, and optionally updates shopping list
    private void findRecipesByIngredients() {
        List<String> available = promptAvailableIngredients();
        String cuisine = promptCuisineType();

        List<Recipe> matches = userData.getRecipeList().findMatchingRecipes(available, cuisine);
        if (matches.isEmpty()) {
            System.out.println("No matching recipes found.");
            return;
        }

        displayMatches(matches);
        System.out.print("\nAdd ALL missing ingredients to shopping list? (y/n): ");
        if (input.nextLine().equals("y")) {
            updateShoppingList(available, matches);
            System.out.println("Shopping list updated: removed available and added missing ingredients.");
        }
    }

    // EFFECTS: prompts user and returns list of available ingredients
    private List<String> promptAvailableIngredients() {
        System.out.print("Enter available ingredients (comma separated): ");
        String[] parts = input.nextLine().split(",");
        List<String> list = new ArrayList<>();
        for (String s : parts) {
            list.add(s.trim());
        }
        return list;
    }

    // EFFECTS: prompts user for optional cuisine type, returns "" if skipped
    private String promptCuisineType() {
        System.out.print("Enter a cuisine type to filter (or press Enter to skip): ");
        String cuisine = input.nextLine().trim();
        return cuisine.isEmpty() ? "" : cuisine;
    }

    // EFFECTS: displays matching recipes
    private void displayMatches(List<Recipe> matches) {
        System.out.println("Matching recipes:");
        int i = 1;
        for (Recipe r : matches) {
            System.out.println(i++ + ". " + r.getTitle() + " (" + r.getCuisineType() + ")");
        }
    }

    // MODIFIES: this
    // EFFECTS: removes available ingredients and adds missing ones to shopping list
    private void updateShoppingList(List<String> available, List<Recipe> matches) {
        for (String have : available) {
            userData.getShoppingList().removeIngredient(have);
        }
        for (Recipe r : matches) {
            for (String m : userData.getRecipeList().getMissingIngredients(r, available)) {
                userData.getShoppingList().addIngredientToBuy(m);
            }
        }
    }

    // EFFECTS: displays current shopping list
    private void viewShoppingList() {
        List<String> items = userData.getShoppingList().getIngredientsInShoppingList();
        if (items.isEmpty()) {
            System.out.println("Your shopping list is empty.");
        } else {
            System.out.println("Shopping List:");
            for (String item : items) {
                System.out.println(" - " + item);
            }
        }
    }
    
    private void saveUserData() {
        try {
            jsonWriter.open();
            jsonWriter.write(userData);
            jsonWriter.close();
            System.out.println("Data saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }
    
    private void loadUserData() {
        try {
            userData = jsonReader.read();
            System.out.println("Data loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}