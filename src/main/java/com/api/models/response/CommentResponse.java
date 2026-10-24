package com.api.models.response;

public class CommentResponse {
	private int id;
	private String body;
	private int postId;
	private int likes;
	private CommentUser user;

	public CommentResponse() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public int getPostId() {
		return postId;
	}

	public void setPostId(int postId) {
		this.postId = postId;
	}

	public int getLikes() {
		return likes;
	}

	public void setLikes(int likes) {
		this.likes = likes;
	}

	public CommentUser getUser() {
		return user;
	}

	public void setUser(CommentUser user) {
		this.user = user;
	}

	public static class CommentUser {
		private int id;
		private String username;

		public CommentUser() {
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}
	}
}