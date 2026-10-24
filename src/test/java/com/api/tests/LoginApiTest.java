package com.api.tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import com.api.functionalities.AuthServices;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;

import io.restassured.response.Response;

public class LoginApiTest {

	@Test(priority = 1)
	public void verifyLoginWithValidParameters() {
		LoginRequest loginrequest= new LoginRequest("emilys", "emilyspass");
		AuthServices authservices = new AuthServices();
		Response response = authservices.login(loginrequest);
		Assert.assertEquals(response.getStatusCode(), 200);
		LoginResponse loginresponse = response.as(LoginResponse.class);
		Assert.assertEquals(loginresponse.getUsername(), "emilys");
		Assert.assertNotNull(loginresponse.getAccessToken());
		Assert.assertFalse(loginresponse.getAccessToken().isEmpty());
	}

	@Test
	public void verifyLoginWithInvalidCredentials() {
		LoginRequest loginrequest = new LoginRequest("emilys", "invalid-password");
		AuthServices authservices = new AuthServices();
		Response response = authservices.login(loginrequest);

		Assert.assertEquals(response.getStatusCode(), 400);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}

	@Test
	public void verifyLoginDetailsWithToken() {
		LoginRequest loginrequest= new LoginRequest("emilys", "emilyspass");
		AuthServices authservices = new AuthServices();
		Response response = authservices.login(loginrequest);
		Assert.assertEquals(response.getStatusCode(), 200);
		LoginResponse loginresponse = response.as(LoginResponse.class);
		response = authservices.getUserDetails(loginresponse.getAccessToken());
		Assert.assertEquals(response.getStatusCode(), 200);
		UserProfileResponse userProfile = response.as(UserProfileResponse.class);

		Assert.assertEquals(userProfile.getUsername(), loginresponse.getUsername());
		Assert.assertEquals(userProfile.getEmail(), loginresponse.getEmail());
	}
	
}
