package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class ShoppingListTest {
    private ShoppingList testShoppingList;
    private Ingredient egg;
    private Ingredient tomato;

    @BeforeEach
    void runBefore() {
        testShoppingList = new ShoppingList();
        egg = new Ingredient("egg");
        tomato = new Ingredient("tomato");
    }

    @Test
    void testConstructor() {
        assertEquals(0, testShoppingList.getItems().size());
        assertTrue(testShoppingList.getItems().isEmpty());
    }

    @Test
    void testAddItem(){
        testShoppingList.addItem(egg);
        testShoppingList.addItem(tomato);
        assertEquals(2, testShoppingList.getItems().size());
        assertTrue(testShoppingList.getItems().contains(egg));
        assertEquals("tomato",testShoppingList.getItems().get(1).getName());
    }

    @Test
    void testRemoveItem() {
        testShoppingList.addItem(egg);
        testShoppingList.addItem(tomato);
        testShoppingList.removeItem(egg);
        assertEquals(1,testShoppingList.getItems().size());
        assertFalse(testShoppingList.getItems().contains(egg));
    }
    
    @Test
    void testClearList() {
        testShoppingList.addItem(egg);
        testShoppingList.addItem(tomato);
        testShoppingList.clearList();
        assertEquals(0, testShoppingList.getItems().size());
    }
}
