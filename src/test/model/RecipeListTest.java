package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecipeListTest {
    private RecipeList testRecipeList;
    private Recipe tomatoEgg;
    private Recipe pancake;

    @BeforeEach
    void runBefore() {
        testRecipeList = new RecipeList();

        tomatoEgg = new Recipe("Tomato egg stir-fry", "Asian", Arrays.asList(
            new Ingredient("tomato"),
            new Ingredient("egg")
        ));
        pancake = new Recipe("Pancake", "Western", Arrays.asList(
            new Ingredient("flour"),
            new Ingredient("egg"),
            new Ingredient("milk")
        ));

        testRecipeList.addNewRecipe(tomatoEgg);
        testRecipeList.addNewRecipe(pancake);
    }

    @Test
    void testConstructor() {
        RecipeList emptyBook = new RecipeList();
        assertTrue(emptyBook.getAllRecipes().isEmpty());
    }

    @Test
    void testAddNewRecipe() {
        Recipe curry = new Recipe("Curry", "Asian", Arrays.asList(
                new Ingredient("chicken"), new Ingredient("curry powder")));
        testRecipeList.addNewRecipe(curry);
        assertEquals(3, testRecipeList.getAllRecipes().size());
    }

    @Test
    void testAddRecipeAndGetAllRecipes() {
        assertEquals(2, testRecipeList.getAllRecipes().size());
        assertTrue(testRecipeList.getAllRecipes().contains(tomatoEgg));
        assertTrue(testRecipeList.getAllRecipes().contains(pancake));
    }

    @Test
    void testRemoveRecipe() {
        testRecipeList.removeRecipe(tomatoEgg);
        assertEquals(1, testRecipeList.getAllRecipes().size());
        assertFalse(testRecipeList.getAllRecipes().contains(tomatoEgg));
    }

    @Test
    void testGetAllRecipeNames() {
        List<String> names = testRecipeList.getAllRecipeNames();
        assertTrue(names.contains("Tomato egg stir-fry"));
        assertTrue(names.contains("Pancake"));
    }

    @Test
    void testFindMatchingRecipesOnlyIngredients() {
        List<String> available = Arrays.asList("tomato", "egg");
        List<Recipe> matched = testRecipeList.findMatchingRecipes(available, "");
        assertEquals(2, matched.size());
    }

    @Test
    void testFindMatchingRecipesWithCuisine() {
        List<String> available = Arrays.asList("tomato", "egg");
        List<Recipe> matched = testRecipeList.findMatchingRecipes(available, "Asian");
        assertEquals(1, matched.size());
        assertEquals("Tomato egg stir-fry", matched.get(0).getName());
    }

    @Test
    void testFindMatchingRecipesNoMatch() {
        List<String> available = Arrays.asList("tomato");
        List<Recipe> matched = testRecipeList.findMatchingRecipes(available, "Western");
        assertTrue(matched.isEmpty());
    }

    @Test
    void testGetMissingIngredientsNoMissing() {
        List<String> available = Arrays.asList("tomato", "egg");

        List<String> missing = testRecipeList.getMissingIngredients(tomatoEgg, available);
        assertEquals(0, missing.size());
    }
    
    @Test
    void testGetMissingIngredientsHasMissing() {
        List<String> available = new ArrayList<>();
        available.add("egg");
        List<String> missing = testRecipeList.getMissingIngredients(tomatoEgg, available);
        assertEquals(1, missing.size());
        assertTrue(missing.contains("tomato"));
    }
}
