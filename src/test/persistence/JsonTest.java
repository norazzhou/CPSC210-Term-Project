package persistence;

import model.Ingredient;
import model.Recipe;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {

    protected void checkIngredient(String name, Ingredient ingredient) {
        assertEquals(name, ingredient.getName());
    }

    protected void checkRecipe(String title, String cuisineType, Recipe recipe) {
        assertEquals(title, recipe.getTitle());
        assertEquals(cuisineType, recipe.getCuisineType());
    }
}
