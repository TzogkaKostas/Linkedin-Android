package com.example.linkedin.Model;


public class Reaction {
	private Integer userId;
	private Integer postId;

	public Reaction(Integer userId, Integer postId) {
		this.userId = userId;
		this.postId = postId;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getPostId() {
		return postId;
	}

	public void setPostId(Integer postId) {
		this.postId = postId;
	}
}