package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecipeListTest {
    private RecipeList testRecipeList;
    private Recipe r1;
    private Recipe r2;

    @BeforeEach
    void runBefore() {
        testRecipeList = new RecipeList();
        List<Ingredient> ing1 = new ArrayList<>();
        ing1.add(new Ingredient("tomato"));
        ing1.add(new Ingredient("egg"));

        List<Ingredient> ing2 = new ArrayList<>();
        ing2.add(new Ingredient("flour"));
        ing2.add(new Ingredient("egg"));
        ing2.add(new Ingredient("milk"));

        r1 = new Recipe("Tomato egg stir-fry", "Asian", ing1);
        r2 = new Recipe("Pancake", "Western", ing2);

    }

    @Test
    void TestConstructor() {
        assertEquals(0, testRecipeList.getAllRecipes().size());
        assertTrue(testRecipeList.getAllRecipes().isEmpty());
    }

    @Test
    void testAddRecipeAndGetAllRecipes() {
        testRecipeList.addNewRecipe(r1);
        testRecipeList.addNewRecipe(r2);
        assertEquals(2, testRecipeList.getAllRecipes().size());
        assertTrue(testRecipeList.getAllRecipes().contains(r1));
        assertTrue(testRecipeList.getAllRecipes().contains(r2));
    }

    @Test
    void testRemoveRecipe() {
        testRecipeList.addNewRecipe(r1);
        testRecipeList.addNewRecipe(r2);
        testRecipeList.removeRecipe(r1);
        assertEquals(1, testRecipeList.getAllRecipes().size());
        assertFalse(testRecipeList.getAllRecipes().contains(r1));
    }

    @Test
    void testFilterByCuisine() {
        testRecipeList.addNewRecipe(r1);
        testRecipeList.addNewRecipe(r2);
        List<Recipe> asian = testRecipeList.filterByCuisine("Asian");
        assertEquals(1, asian.size());
        assertEquals("Tomato Egg Stir Fry", asian.get(0).getName());
    }
}
