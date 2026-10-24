package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.AuthServices;

import io.restassured.response.Response;

public class AuthAuthorizationApiTest {
	@Test
	public void verifyUserDetailsRejectsInvalidToken() {
		AuthServices authServices = new AuthServices();
		Response response = authServices.getUserDetails("invalid-token");

		Assert.assertEquals(response.getStatusCode(), 401);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}