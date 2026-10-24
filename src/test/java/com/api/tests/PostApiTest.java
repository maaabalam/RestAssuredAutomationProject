package com.api.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.functionalities.PostServices;
import com.api.models.response.PostResponse;

import io.restassured.response.Response;

public class PostApiTest {
	@Test
	public void verifyGetPostById() {
		Response response = new PostServices().getPost("1");
		PostResponse post = response.as(PostResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(post.getId(), 1);
		Assert.assertNotNull(post.getTitle());
	}

	@Test
	public void verifyGetPostsByUser() {
		Response response = new PostServices().getPostsByUser("1");
		java.util.List<PostResponse> posts = response.jsonPath().getList("posts", PostResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertEquals(posts.get(0).getUserId(), 1);
	}

	@Test
	public void verifySearchPostsWithMatchingTerm() {
		Response response = new PostServices().searchPosts("the");
		List<PostResponse> posts = response.jsonPath().getList("posts", PostResponse.class);

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertTrue(response.jsonPath().getInt("total") > 0);
		Assert.assertFalse(posts.isEmpty());
	}

	@Test
	public void verifySearchPostsWithNoMatches() {
		Response response = new PostServices().searchPosts("no-such-post-automation-test");

		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.jsonPath().getInt("total"), 0);
		Assert.assertTrue(response.jsonPath().getList("posts").isEmpty());
	}

	@Test
	public void verifyGetNonexistentPostReturnsNotFound() {
		Response response = new PostServices().getPost("999999");

		Assert.assertEquals(response.getStatusCode(), 404);
		Assert.assertNotNull(response.jsonPath().getString("message"));
	}
}