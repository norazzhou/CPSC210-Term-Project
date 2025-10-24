package persistence;

import model.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testReaderEmptyUserData() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyUserData.json");
        try {
            UserData userData = reader.read();
            assertTrue(userData.getRecipeList().getRecipes().isEmpty());
            assertTrue(userData.getShoppingList().getIngredientsInShoppingList().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralUserData() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralUserData.json");
        try {
            UserData userData = reader.read();

            List<Recipe> recipes = userData.getRecipeList().getRecipes();
            assertEquals(2, recipes.size());
            checkRecipe("Pasta", "Italian", recipes.get(0));
            checkRecipe("Tomato Egg", "Chinese", recipes.get(1));

            List<String> shoppingItems = userData.getShoppingList().getIngredientsInShoppingList();
            assertEquals(1, shoppingItems.size());
            assertTrue(shoppingItems.contains("egg"));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
