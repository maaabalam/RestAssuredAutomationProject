package com.api.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.CartServices;
import com.api.models.response.CartResponse;

import io.restassured.response.Response;

public class CartApiTest {
	@Test
	public void verifyGetCartById() {
		Response response = new CartServices().getCart("1");
		CartResponse cart = response.as(CartResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(cart.getId(), 1);
		Assert.assertFalse(cart.getProducts().isEmpty());
	}

	@Test
	public void verifyGetCartsByUser() {
		Response response = new CartServices().getCartsByUser("1");
		List<CartResponse> carts = response.jsonPath().getList("carts", CartResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertEquals(carts.get(0).getUserId(), 1);
	}

	@Test
	public void verifyGetNonexistentCartReturnsNotFound() {
		Response response = new CartServices().getCart("999999");

		Assert.assertEquals(response.getStatusCode(), 404);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}