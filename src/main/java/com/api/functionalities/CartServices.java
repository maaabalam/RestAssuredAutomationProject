package com.api.functionalities;

import com.api.base.BaseServiceConfig;

import io.restassured.response.Response;

public class CartServices extends BaseServiceConfig {
	private static final String BASE_PATH = "/carts/";

	public Response getCart(String id) {
		return getrequest(BASE_PATH + id);
	}

	public Response getCartsByUser(String userId) {
		return getrequest(BASE_PATH + "user/" + userId);
	}
}