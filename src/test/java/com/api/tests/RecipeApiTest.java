package com.api.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.RecipeServices;
import com.api.models.response.RecipeResponse;

import io.restassured.response.Response;

public class RecipeApiTest {
	@Test
	public void verifyGetRecipeById() {
		Response response = new RecipeServices().getRecipe("1");
		RecipeResponse recipe = response.as(RecipeResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(recipe.getId(), 1);
		Assert.assertFalse(recipe.getIngredients().isEmpty());
	}

	@Test
	public void verifySearchRecipesWithMatchingTerm() {
		Response response = new RecipeServices().searchRecipes("pizza");
		List<RecipeResponse> recipes = response.jsonPath().getList("recipes", RecipeResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertFalse(recipes.isEmpty());
	}

	@Test
	public void verifySearchRecipesWithNoMatches() {
		Response response = new RecipeServices().searchRecipes("no-such-recipe-automation-test");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("total"), 0);
		Assert.assertTrue(response.jsonPath().getList("recipes").isEmpty());
	}

	@Test
	public void verifyGetNonexistentRecipeReturnsNotFound() {
		Response response = new RecipeServices().getRecipe("999999");

		Assert.assertEquals(response.getStatusCode(), 404);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}