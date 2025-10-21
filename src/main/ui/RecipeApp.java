package ui;

import model.Ingredient;
import model.Recipe;
import model.RecipeList;
import model.ShoppingList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Recipe application
public class RecipeApp {
    private RecipeList recipeList;
    private ShoppingList shoppingList;
    private Scanner input;

    // EFFECTS: runs the recipe application
    public RecipeApp() {
        runRecipeApp();
    }

    // MODIFIES: this
    // EFFECTS: processes user input and user command
    private void runRecipeApp() {
        input = new Scanner(System.in);
        recipeList = new RecipeList();
        shoppingList = new ShoppingList();

        System.out.println("Welcome to the Recipe Finder!");
        boolean keepGoing = true;

        while (keepGoing) {
            displayMenu();
            String command = input.nextLine();

            switch (command) {
                case "1":
                    addRecipe();
                    break;
                case "2":
                    viewRecipes();
                    break;
                case "3":
                    findRecipesByIngredients();
                    break;
                case "4":
                    viewShoppingList();
                    break;
                case "5":
                    keepGoing = false;
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }

        System.out.println("Goodbye!");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("1 -> Add a new recipe");
        System.out.println("2 -> View all recipes");
        System.out.println("3 -> Find recipes by available ingredients");
        System.out.println("4 -> View shopping list");
        System.out.println("5 -> Quit");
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
        recipeList.addNewRecipe(recipe);
        System.out.println("Recipe added successfully!");
    }

    // EFFECTS: prints all recipe titles in the recipe list
    private void viewRecipes() {
        List<Recipe> recipes = recipeList.getRecipes();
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
    // EFFECTS: prompts user for available ingredients and optional cuisine, then displays matching recipes
    private void findRecipesByIngredients() {
        System.out.print("Enter available ingredients (comma separated): ");
        String[] parts = input.nextLine().split(",");
        List<String> available = new ArrayList<>();
        for (String s : parts) {
            available.add(s);
        }

        System.out.print("Enter a cuisine type to filter (or press Enter to skip): ");
        String cuisine = input.nextLine();
        if (cuisine.isEmpty()) {
            cuisine = "";
        }

        List<Recipe> matches = recipeList.findMatchingRecipes(available, cuisine);
        if (matches.isEmpty()) {
            System.out.println("No matching recipes found.");
        } else {
            System.out.println("Matching recipes:");
            int index = 1;
            for (Recipe r : matches) {
                System.out.println(index + ". " + r.getTitle() + " (" + r.getCuisineType() + ")");
                index++;
            }
            
            System.out.print("\nWould you like to add ALL missing ingredients to shopping list? (y/n): ");
            if (input.nextLine().equals("y")) {
                for (Recipe r : matches) {
                    List<String> missing = recipeList.getMissingIngredients(r, available);
                    for (String m : missing) {
                        shoppingList.addIngredientToBuy(m);
                    }
                }
                System.out.println("All missing ingredients added to shopping list.");
            }
        }
    }

    // EFFECTS: displays current shopping list
    private void viewShoppingList() {
        List<String> items = shoppingList.getIngredientsInShoppingList();
        if (items.isEmpty()) {
            System.out.println("Your shopping list is empty.");
        } else {
            System.out.println("Shopping List:");
            for (String item : items) {
                System.out.println(" - " + item);
            }
        }
    }
}