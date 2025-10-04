package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RecipeTest {
    private Recipe omelette;
    private Recipe tomatoEgg;
    private Ingredient egg;
    private Ingredient tomato;
    private List<Ingredient> ingredientsA;
    private List<Ingredient> ingredientsB;

    @BeforeEach
    void runBefore() {
        List<Ingredient> ingredientsA = new ArrayList<>();
        ingredientsA.add(tomato);

        List<Ingredient> ingredientsB = new ArrayList<>();
        ingredientsB.add(tomato);
        ingredientsB.add(egg);

        omelette = new Recipe("Omelette","Western", ingredientsB);
        tomatoEgg = new Recipe("Tomato egg stir-fry","Asian", ingredientsB);

    }

    @Test
    void testConstructor() {
        assertEquals("omelette",omelette.getName());
        assertEquals("Western",omelette.getCuisineType());
        assertEquals(ingredientsA,omelette.getIngredients());

        assertEquals("Tomato egg stir-fry",tomatoEgg.getName());
        assertEquals("Asian",tomatoEgg.getCuisineType());
        assertEquals(ingredientsB,tomatoEgg.getIngredients());
    }

    @Test
    void testAddIngredient() {
        Ingredient butter = new Ingredient("butter");
        ingredientsA.add(butter);
        assertEquals(ingredientsA,omelette.getIngredients());
        assertTrue(omelette.getIngredients().contains(butter));
        assertEquals(2, omelette.getIngredients().size());

        Ingredient cheese = new Ingredient("cheese");
        ingredientsA.add(cheese);
        assertEquals(ingredientsA,omelette.getIngredients());
        assertTrue(omelette.getIngredients().contains(cheese));
        assertEquals(3, omelette.getIngredients().size());
    }

    @Test
    void testRemoveIngredient() {
        ingredientsB.remove(egg);
        assertEquals(ingredientsB,tomatoEgg.getIngredients());
        assertFalse(tomatoEgg.getIngredients().contains(egg));
        assertEquals(1, tomatoEgg.getIngredients().size());
    }
}
