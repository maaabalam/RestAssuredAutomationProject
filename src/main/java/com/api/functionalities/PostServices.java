package com.api.functionalities;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.api.base.BaseServiceConfig;

import io.restassured.response.Response;

public class PostServices extends BaseServiceConfig {
	private static final String BASE_PATH = "/posts/";

	public Response getPost(String id) {
		return getrequest(BASE_PATH + id);
	}

	public Response getPostsByUser(String userId) {
		return getrequest(BASE_PATH + "user/" + userId);
	}

	public Response searchPosts(String searchTerm) {
		String encodedSearchTerm = URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
		return getrequest(BASE_PATH + "search?q=" + encodedSearchTerm);
	}
}