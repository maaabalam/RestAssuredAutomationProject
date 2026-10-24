package com.api.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.UserServices;
import com.api.models.response.UserResponse;

import io.restassured.response.Response;

public class UserApiTest {
	@Test
	public void verifyGetUserById() {
		Response response = new UserServices().getUser("1");
		UserResponse user = response.as(UserResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(user.getId(), 1);
		Assert.assertNotNull(user.getEmail());
	}

	@Test
	public void verifySearchUsersWithMatchingTerm() {
		Response response = new UserServices().searchUsers("Emily");
		List<UserResponse> users = response.jsonPath().getList("users", UserResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertFalse(users.isEmpty());
	}

	@Test
	public void verifySearchUsersWithNoMatches() {
		Response response = new UserServices().searchUsers("no-such-user-automation-test");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("total"), 0);
		Assert.assertTrue(response.jsonPath().getList("users").isEmpty());
	}

	@Test
	public void verifyGetNonexistentUserReturnsNotFound() {
		Response response = new UserServices().getUser("999999");

		Assert.assertEquals(response.getStatusCode(), 404);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}