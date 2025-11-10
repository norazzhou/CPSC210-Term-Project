package persistence;

import model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
class JsonWriterTest extends JsonTest {
    private Recipe pasta;
    private Recipe stirFry;

    @BeforeEach
    void runBefore() {
        pasta = new Recipe("Pasta", "Italian", Arrays.asList(
            new Ingredient("tomato"),
            new Ingredient("mushroom"),
            new Ingredient("pasta")
            ));

        stirFry = new Recipe("Tomato Egg", "Chinese", Arrays.asList(
            new Ingredient("tomato"),
            new Ingredient("egg")
            ));
    }

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testWriterEmptyUserData() {
        try {
            UserData userData = new UserData();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyUserData.json");
            writer.open();
            writer.write(userData);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyUserData.json");
            userData = reader.read();
            assertEquals(0, userData.getRecipeList().getRecipes().size());
            assertEquals(0, userData.getShoppingList().getIngredientsInShoppingList().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralUserData() {
        try {
            UserData userData = new UserData();

            userData.getRecipeList().addNewRecipe(pasta);
            userData.getRecipeList().addNewRecipe(stirFry);
            userData.getShoppingList().addIngredientToBuy("egg");

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralUserData.json");
            writer.open();
            writer.write(userData);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralUserData.json");
            userData = reader.read();

            List<Recipe> recipes = userData.getRecipeList().getRecipes();
            assertEquals(2, recipes.size());
            checkRecipe("Pasta", "Italian", recipes.get(0));
            checkRecipe("Tomato Egg", "Chinese", recipes.get(1));

            assertEquals(3, recipes.get(0).getIngredients().size());
            checkIngredient("tomato", recipes.get(0).getIngredients().get(0));

            List<String> shoppingItems = userData.getShoppingList().getIngredientsInShoppingList();
            assertEquals(1, shoppingItems.size());
            assertTrue(shoppingItems.contains("egg"));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
