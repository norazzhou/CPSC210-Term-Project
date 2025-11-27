package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShoppingListTest {
    private ShoppingList testShoppingList;
    private RecipeList testRecipeList;
    private Recipe pasta;
    private Recipe tomatoEgg;

    @BeforeEach
    void runBefore() {
        testShoppingList = new ShoppingList();
        testRecipeList = new RecipeList();

        pasta = new Recipe("Tomato pasta", "Western", Arrays.asList(
                new Ingredient("pasta"),
                new Ingredient("tomato"),
                new Ingredient("cheese")
        ));

        tomatoEgg = new Recipe("Tomato egg stir-fry", "Asian", Arrays.asList(
                new Ingredient("tomato"),
                new Ingredient("egg")
        ));

        testRecipeList.addNewRecipe(pasta);
        testRecipeList.addNewRecipe(tomatoEgg);
    }

    @Test
    void testConstructor() {
        assertTrue(testShoppingList.getIngredientsInShoppingList().isEmpty());
    }

    @Test
    void testAddIngredientsToBuy() {
        testShoppingList.addIngredientToBuy("egg");
        testShoppingList.addIngredientToBuy("egg");
        assertEquals(1, testShoppingList.getIngredientsInShoppingList().size());
        assertTrue(testShoppingList.getIngredientsInShoppingList().contains("egg"));
    }

    @Test
    void testRemoveIngredient() {
        testShoppingList.addIngredientToBuy("egg");
        testShoppingList.addIngredientToBuy("pasta");
        testShoppingList.removeIngredient("egg");
        assertEquals(1, testShoppingList.getIngredientsInShoppingList().size());
        assertFalse(testShoppingList.getIngredientsInShoppingList().contains("egg"));
        assertTrue(testShoppingList.getIngredientsInShoppingList().contains("pasta"));
    }
}