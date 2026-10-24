package com.api.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.CommentServices;
import com.api.models.response.CommentResponse;

import io.restassured.response.Response;

public class CommentApiTest {
	@Test
	public void verifyGetCommentById() {
		Response response = new CommentServices().getComment("1");
		CommentResponse comment = response.as(CommentResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(comment.getId(), 1);
		Assert.assertNotNull(comment.getBody());
	}

	@Test
	public void verifyGetCommentsByPost() {
		Response response = new CommentServices().getCommentsByPost("1");
		List<CommentResponse> comments = response.jsonPath().getList("comments", CommentResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertEquals(comments.get(0).getPostId(), 1);
	}

	@Test
	public void verifyGetNonexistentCommentReturnsNotFound() {
		Response response = new CommentServices().getComment("999999");

		Assert.assertEquals(response.getStatusCode(), 404);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}