package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.Products;
import com.api.models.request.ProductAddRequest;
import com.api.models.response.ProductAddResponse;

import io.restassured.response.Response;

public class ProductApiTest {
	@Test(priority = 1)
	public void verifyAddProducts() {
		ProductAddRequest productadd = new ProductAddRequest.builder()
		.setId(10001)
		.setTitle("Iphone 18")
		.setPrice("240000")
		.setEmiOptionAvailable("No")
		.build();
		
		Products products = new Products();
		Response response = products.addProducts(productadd);
		ProductAddResponse productAddResponse = response.as(ProductAddResponse.class);
		
		Assert.assertEquals(response.getStatusCode(), 201);
		Assert.assertEquals(productAddResponse.getTitle(), "Iphone 18");
		Assert.assertTrue(productAddResponse.getId() > 0);
	}

	@Test(priority = 2)
	public void verifyGetProducts() {
		Products products = new Products();
		Response response = products.getProducts("1");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("id"), 1);
		Assert.assertNotNull(response.jsonPath().getString("title"));
	}

	@Test
	public void verifyGetAllProducts() {
		Response response = new Products().getAllProducts();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertFalse(response.jsonPath().getList("products").isEmpty());
	}

	@Test
	public void verifySearchProductsWithMatchingTerm() {
		Response response = new Products().searchProducts("phone");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertFalse(response.jsonPath().getList("products").isEmpty());
	}

	@Test
	public void verifySearchProductsWithNoMatches() {
		Response response = new Products().searchProducts("no-such-product-automation-test");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("total"), 0);
		Assert.assertTrue(response.jsonPath().getList("products").isEmpty());
	}

	@Test
	public void verifyGetProductCategories() {
		Response response = new Products().getCategories();

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertFalse(response.jsonPath().getList("$").isEmpty());
	}

	@Test
	public void verifyGetProductsByCategory() {
		Response response = new Products().getProductsByCategory("smartphones");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertFalse(response.jsonPath().getList("products").isEmpty());
		Assert.assertEquals(response.jsonPath().getString("products[0].category"), "smartphones");
	}

	@Test
	public void verifyGetNonexistentProductReturnsNotFound() {
		Response response = new Products().getProduct("999999");

		Assert.assertEquals(response.getStatusCode(), 404);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}
