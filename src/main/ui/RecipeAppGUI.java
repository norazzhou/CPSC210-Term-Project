package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@ExcludeFromJacocoGeneratedReport
// GUI version of RecipeApp
public class RecipeAppGUI extends JFrame {
    private static final String JSON_STORE = "./data/userData.json";

    private UserData userData;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JTextArea recipeArea;
    private JTextArea matchingArea;
    private JTextArea shoppingArea;

    // EFFECTS: constructs and runs the GUI recipe application
    public RecipeAppGUI() {
        super("Shopping List Generator");

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        userData = new UserData();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLayout(new BorderLayout());
        setResizable(false);

        addControlButtons();
        addDisplayAreas();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: creates 3-column display areas for Recipes, Matches, Shopping List
    private void addDisplayAreas() {
        JPanel displayPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        displayPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        recipeArea = createTextArea("Recipes");
        matchingArea = createTextArea("Matching Recipes");
        shoppingArea = createTextArea("Shopping List");

        displayPanel.add(new JScrollPane(recipeArea));
        displayPanel.add(new JScrollPane(matchingArea));
        displayPanel.add(new JScrollPane(shoppingArea));

        add(displayPanel, BorderLayout.CENTER);
    }

    // EFFECTS: helper to create a titled text area
    private JTextArea createTextArea(String title) {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        area.setBorder(BorderFactory.createTitledBorder(title));
        return area;
    }

    // MODIFIES: this
    // EFFECTS: adds control buttons for all actions
    private void addControlButtons() {
        JPanel buttonPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        buttonPanel.add(new JButton(new AddRecipeAction()));
        buttonPanel.add(new JButton(new ViewRecipesAction()));
        buttonPanel.add(new JButton(new FindRecipeAction()));
        buttonPanel.add(new JButton(new ViewShoppingListAction()));
        buttonPanel.add(new JButton(new SaveDataAction()));
        buttonPanel.add(new JButton(new LoadDataAction()));

        add(buttonPanel, BorderLayout.WEST);
    }

    @ExcludeFromJacocoGeneratedReport
    // Adds a new recipe
    private class AddRecipeAction extends AbstractAction {
        AddRecipeAction() { 
            super("Add Recipe");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String title = JOptionPane.showInputDialog("Enter recipe title:");
            if (title == null || title.isEmpty()) {
                return;
            }

            String cuisine = JOptionPane.showInputDialog("Enter cuisine type:");
            if (cuisine == null) {
                return;
            }

            List<Ingredient> ingredients = new ArrayList<>();
            while (true) {
                {
                    String ing = JOptionPane.showInputDialog("Enter ingredient (or press Enter to finish):");
                    if (ing == null || ing.isEmpty()) {
                        break;
                    }
                    ingredients.add(new Ingredient(ing));
                }
            }

            Recipe recipe = new Recipe(title, cuisine, ingredients);
            userData.getRecipeList().addNewRecipe(recipe);
            recipeArea.setText("Recipe added: " + title);
        }
    }

    @ExcludeFromJacocoGeneratedReport
    // Displays all recipes
    private class ViewRecipesAction extends AbstractAction {
        ViewRecipesAction() {
            super("View Recipes");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            List<Recipe> recipes = userData.getRecipeList().getRecipes();
            if (recipes.isEmpty()) {
                recipeArea.setText("No recipes in your collection.");
            } else {
                StringBuilder sb = new StringBuilder("Your Recipes:\n\n");
                for (Recipe r : recipes) {
                    sb.append("• ").append(r.getTitle()).append(" (").append(r.getCuisineType()).append(")\n");
                    for (Ingredient ing : r.getIngredients()) {
                        sb.append("   - ").append(ing.getName()).append("\n");
                    }
                    sb.append("\n");
                }
                recipeArea.setText(sb.toString());
            }
        }
    }

    @ExcludeFromJacocoGeneratedReport
    // Finds matching recipes based on ingredients
    private class FindRecipeAction extends AbstractAction {
        FindRecipeAction() {
            super("Find Recipes");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            List<String> available = getAvailableIngredients();
            if (available == null) {
                return;
            }

            String cuisine = getCuisineType();
            List<Recipe> matches = userData.getRecipeList().findMatchingRecipes(available, cuisine);

            if (matches.isEmpty()) {
                showNoMatchMessage();
            } else {
                displayMatches(matches);
                if (confirmAddToShoppingList()) {
                    updateShoppingList(available, matches);
                    shoppingArea.setText("Shopping list updated\nwith missing ingredients.");
                }
            }
        }

        // MODIFIES: this
        // EFFECTS: prompts the user to enter available ingredients, returns a list of trimmed ingredient names.
        //          If user cancels or leaves empty, returns null.
        private List<String> getAvailableIngredients() {
            String input = JOptionPane.showInputDialog("Enter available ingredients (comma separated):");
            if (input == null || input.isEmpty()) {
                return null;
            }

            List<String> ingredients = new ArrayList<>();
            for (String s : input.split(",")) {
                ingredients.add(s.trim());
            }
            return ingredients;
        }

        // MODIFIES: this
        // EFFECTS: prompts the user to enter a cuisine type; returns empty string if user cancels.
        private String getCuisineType() {
            String cuisine = JOptionPane.showInputDialog("Enter cuisine type (or leave empty):");
            return (cuisine == null) ? "" : cuisine;
        }

        // MODIFIES: this
        // EFFECTS: updates the matchingArea to display a message indicating no matches found.
        private void showNoMatchMessage() {
            matchingArea.setText("No matching recipes found.");
        }

        // REQUIRES: matches is not null
        // MODIFIES: this
        // EFFECTS: displays a formatted list of matched recipes in the matchingArea.
        private void displayMatches(List<Recipe> matches) {
            StringBuilder sb = new StringBuilder("Matching Recipes:\n\n");
            for (Recipe r : matches) {
                sb.append("• ").append(r.getTitle()).append(" (").append(r.getCuisineType()).append(")\n");
            }
            matchingArea.setText(sb.toString());
        }

        // MODIFIES: this
        // EFFECTS: asks the user if they want to add missing ingredients to the shopping list;
        //          returns true if user selects YES.
        private boolean confirmAddToShoppingList() {
            int response = JOptionPane.showConfirmDialog(
                    null,
                    "Add all missing ingredients to shopping list?",
                    "Update Shopping List",
                    JOptionPane.YES_NO_OPTION
            );
            return response == JOptionPane.YES_OPTION;
        }
    }

    @ExcludeFromJacocoGeneratedReport
    // Displays shopping list
    private class ViewShoppingListAction extends AbstractAction {
        ViewShoppingListAction() { 
            super("View Shopping List");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            List<String> items = userData.getShoppingList().getIngredientsInShoppingList();
            if (items.isEmpty()) {
                shoppingArea.setText("Shopping list is empty.");
            } else {
                StringBuilder sb = new StringBuilder("Shopping List:\n\n");
                for (String item : items) {
                    sb.append("• ").append(item).append("\n");
                }
                shoppingArea.setText(sb.toString());
            }
        }
    }

    @ExcludeFromJacocoGeneratedReport
    // Saves user data to JSON
    private class SaveDataAction extends AbstractAction {
        SaveDataAction() { 
            super("Save Data"); 
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                jsonWriter.open();
                jsonWriter.write(userData);
                jsonWriter.close();
                JOptionPane.showMessageDialog(null, "Data saved to " + JSON_STORE);
            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "Unable to save data: " + ex.getMessage());
            }
        }
    }

    @ExcludeFromJacocoGeneratedReport
    // Loads user data from JSON
    private class LoadDataAction extends AbstractAction {
        LoadDataAction() { 
            super("Load Data"); 
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                userData = jsonReader.read();
                JOptionPane.showMessageDialog(null, "Data loaded from " + JSON_STORE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Unable to load data: " + ex.getMessage());
            }
        }
    }

    // MODIFIES: this, userData.shoppingList
    // EFFECTS: clears the existing shopping list, then adds all missing ingredients from the matched recipes.
    //          Missing ingredients are those found in the recipes but not in the available ingredient list.
    private void updateShoppingList(List<String> available, List<Recipe> matches) {
        userData.getShoppingList().getIngredientsInShoppingList().clear();
        for (Recipe r : matches) {
            for (String m : userData.getRecipeList().getMissingIngredients(r, available)) {
                userData.getShoppingList().addIngredientToBuy(m);
            }
        }
    } 
}