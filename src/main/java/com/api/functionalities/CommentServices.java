package com.api.functionalities;

import com.api.base.BaseServiceConfig;

import io.restassured.response.Response;

public class CommentServices extends BaseServiceConfig {
	private static final String BASE_PATH = "/comments/";

	public Response getComment(String id) {
		return getrequest(BASE_PATH + id);
	}

	public Response getCommentsByPost(String postId) {
		return getrequest(BASE_PATH + "post/" + postId);
	}
}