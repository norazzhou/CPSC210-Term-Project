package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// GUI version of RecipeApp
public class RecipeAppGUI extends JFrame {
    private static final String JSON_STORE = "./data/userData.json";

    private UserData userData;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JTextArea displayArea;

    // EFFECTS: constructs and runs the GUI recipe application
    public RecipeAppGUI() {
        super("Recipe Finder");

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        userData = new UserData();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLayout(new BorderLayout());
        setResizable(false);

        addControlButtons();
        addDisplayArea();

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: creates the main display area for text output
    private void addDisplayArea() {
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        displayArea.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: adds control buttons for each feature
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

    // Adds a new recipe
    private class AddRecipeAction extends AbstractAction {
        AddRecipeAction() {
            super("Add Recipe");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String title = JOptionPane.showInputDialog("Enter recipe title:");
            if (title == null || title.isEmpty()) return;

            String cuisine = JOptionPane.showInputDialog("Enter cuisine type:");
            if (cuisine == null) return;

            List<Ingredient> ingredients = new ArrayList<>();
            while (true) {
                String ing = JOptionPane.showInputDialog("Enter ingredient (or press Cancel to finish):");
                if (ing == null || ing.isEmpty()) break;
                ingredients.add(new Ingredient(ing));
            }

            Recipe recipe = new Recipe(title, cuisine, ingredients);
            userData.getRecipeList().addNewRecipe(recipe);
            display("Recipe added: " + title);
        }
    }

    // Views all recipes
    private class ViewRecipesAction extends AbstractAction {
        ViewRecipesAction() {
            super("View Recipes");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            List<Recipe> recipes = userData.getRecipeList().getRecipes();
            if (recipes.isEmpty()) {
                display("No recipes in your collection.");
            } else {
                StringBuilder sb = new StringBuilder("Your Recipes:\n\n");
                for (Recipe r : recipes) {
                    sb.append("• ").append(r.getTitle()).append(" (").append(r.getCuisineType()).append(")\n");
                    for (Ingredient ing : r.getIngredients()) {
                        sb.append("   - ").append(ing.getName()).append("\n");
                    }
                    sb.append("\n");
                }
                display(sb.toString());
            }
        }
    }

    // Finds matching recipes
    private class FindRecipeAction extends AbstractAction {
        FindRecipeAction() {
            super("Find Recipes");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String availableInput = JOptionPane.showInputDialog("Enter available ingredients (comma separated):");
            if (availableInput == null || availableInput.isEmpty()) return;

            String cuisine = JOptionPane.showInputDialog("Enter cuisine type (or leave empty):");
            if (cuisine == null) cuisine = "";

            List<String> available = new ArrayList<>();
            for (String s : availableInput.split(",")) {
                available.add(s.trim());
            }

            List<Recipe> matches = userData.getRecipeList().findMatchingRecipes(available, cuisine);

            if (matches.isEmpty()) {
                display("No matching recipes found.");
            } else {
                StringBuilder sb = new StringBuilder("Matching Recipes:\n\n");
                for (Recipe r : matches) {
                    sb.append("• ").append(r.getTitle()).append(" (").append(r.getCuisineType()).append(")\n");
                }
                display(sb.toString());

                int addToList = JOptionPane.showConfirmDialog(null,
                        "Add all missing ingredients to shopping list?", "Update Shopping List",
                        JOptionPane.YES_NO_OPTION);

                if (addToList == JOptionPane.YES_OPTION) {
                    updateShoppingList(available, matches);
                    display("Shopping list updated with missing ingredients.");
                }
            }
        }
    }

    // Displays shopping list
    private class ViewShoppingListAction extends AbstractAction {
        ViewShoppingListAction() {
            super("View Shopping List");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            List<String> items = userData.getShoppingList().getIngredientsInShoppingList();
            if (items.isEmpty()) {
                display("Shopping list is empty.");
            } else {
                StringBuilder sb = new StringBuilder("Shopping List:\n\n");
                for (String item : items) {
                    sb.append("• ").append(item).append("\n");
                }
                display(sb.toString());
            }
        }
    }

    // Saves data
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
                display("Data saved to " + JSON_STORE);
            } catch (FileNotFoundException ex) {
                display("Unable to save data: " + ex.getMessage());
            }
        }
    }

    // Loads data
    private class LoadDataAction extends AbstractAction {
        LoadDataAction() {
            super("Load Data");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                userData = jsonReader.read();
                display("Data loaded from " + JSON_STORE);
            } catch (IOException ex) {
                display("Unable to load data: " + ex.getMessage());
            }
        }
    }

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

    private void display(String text) {
        displayArea.setText(text);
    }
}
