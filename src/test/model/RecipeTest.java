package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecipeTest {
    private Recipe testRecipe;
    private Ingredient tomato;
    private Ingredient egg;

    @BeforeEach
    void runBefore() {
        tomato = new Ingredient("tomato");
        egg = new Ingredient("egg");

        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(tomato);
        ingredients.add(egg);

        testRecipe = new Recipe("Tomato egg stir-fry", "Asian", ingredients);
    }

    @Test
    void testConstructor() {
        assertEquals("Tomato egg stir-fry", testRecipe.getName());
        assertEquals("Asian", testRecipe.getCuisineType());
        assertEquals(2, testRecipe.getIngredients().size());
    }



    @Test
    void testMatchesAnyTrue() {
    List<String> available = new ArrayList<>();
    available.add("egg");
    assertTrue(testRecipe.matchesAny(available));
}

    @Test
    void testMatchesAnyFalse() {
    List<String> available = new ArrayList<>();
    available.add("beef");
    assertFalse(testRecipe.matchesAny(available));
}

@Test
void testMatchesAnyMultiple() {
    List<String> available = new ArrayList<>();
    available.add("beef");
    available.add("tomato");
    available.add("onion");
    assertTrue(testRecipe.matchesAny(available));
}

@Test
void testMatchesAnyEmptyList() {
    List<String> available = new ArrayList<>();
    assertFalse(testRecipe.matchesAny(available));
}

     @Test
    void testgetMissingIngredients() {
        List<String> available = new ArrayList<>();
        available.add("tomato");

        List<String> missing = testRecipe.getMissingIngredients(available);
        assertEquals(1, missing.size());
        assertTrue(missing.contains("egg"));
    }
}
