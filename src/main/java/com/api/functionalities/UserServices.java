package com.api.functionalities;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.api.base.BaseServiceConfig;

import io.restassured.response.Response;

public class UserServices extends BaseServiceConfig {
	private static final String BASE_PATH = "/users/";

	public Response getUser(String id) {
		return getrequest(BASE_PATH + id);
	}

	public Response searchUsers(String searchTerm) {
		String encodedSearchTerm = URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
		return getrequest(BASE_PATH + "search?q=" + encodedSearchTerm);
	}
}