package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("RecipeBook Tests")
public class RecipeBookTest {

    @Test
    @DisplayName("Test adding a recipe to the recipe book")
    void testAddRecipe() {
        RecipeBook b = new RecipeBook();
        Recipe r = new Recipe();
        r.setName("Coffee");

        assertTrue(b.addRecipe(r));
    }

    @Test
    @DisplayName("Test adding a duplicate recipe to the recipe book")
    void testAddDuplicateRecipe() {
        RecipeBook b = new RecipeBook();
        Recipe r = new Recipe();
        r.setName("Coffee");

        b.addRecipe(r);
        assertFalse(b.addRecipe(r)); 
   }

    @Test
    @DisplayName("Test adding a recipe when the recipe book is full")
    void testAddRecipeWhenFull() {
        RecipeBook b = new RecipeBook();

        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("R" + i);
            assertTrue(b.addRecipe(r));
        }

        Recipe extra = new Recipe();
        extra.setName("Extra");

        assertFalse(b.addRecipe(extra));
    }

    @Test
    @DisplayName("Test deleting a recipe from the recipe book")
    void testDeleteRecipe() {
        RecipeBook b = new RecipeBook();
        Recipe r = new Recipe();
        r.setName("Coffee");

        b.addRecipe(r);

        String deleted = b.deleteRecipe(0);
        assertEquals("Coffee", deleted);
    }

    @Test
    @DisplayName("Test deleting a recipe from an empty slot in the recipe book")
    void testDeleteEmptySlot() {
        RecipeBook b = new RecipeBook();

        assertNull(b.deleteRecipe(0));
    }

    @Test
    @DisplayName("Test editing a recipe in the recipe book")
    void testEditRecipe() {
        RecipeBook b = new RecipeBook();

        Recipe r1 = new Recipe();
        r1.setName("Old");

        b.addRecipe(r1);

        Recipe r2 = new Recipe();
        r2.setName("New");

        String oldName = b.editRecipe(0, r2);

        assertEquals("Old", oldName);
        assertEquals("", b.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("Test editing a recipe in an empty slot in the recipe book")
    void testEditEmptySlot() {
        RecipeBook b = new RecipeBook();

        Recipe r = new Recipe();
        r.setName("New");

        assertNull(b.editRecipe(0, r));
    }
}