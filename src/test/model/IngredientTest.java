package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IngredientTest {
    private Ingredient egg;
    private Ingredient tomato;

    @BeforeEach
    void runBefore() {
        egg = new Ingredient("egg");
        tomato = new Ingredient("tomato");
    }

    @Test
    void testConstructor() {
        assertEquals("egg",egg.getName());
        assertEquals("tomato",tomato.getName());
    }

    @Test
    void testEqualsSameName() {
        Ingredient testIngredient = new Ingredient("tomato");
        assertTrue(tomato.equals(testIngredient));
        assertFalse(egg.equals(testIngredient));
    }
}
