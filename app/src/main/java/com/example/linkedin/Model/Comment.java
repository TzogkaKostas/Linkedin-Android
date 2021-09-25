package com.example.linkedin.Model;

public class Comment {
	private Integer commentId;
	private String commentText;
	private Integer userIdCreator;
	private Integer postId;


	public Integer getCommentId() {
		return commentId;
	}

	public void setCommentId(Integer commentId) {
		this.commentId = commentId;
	}

	public String getCommentText() {
		return commentText;
	}

	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}

	public Integer getUserIdCreator() {
		return userIdCreator;
	}

	public void setUserIdCreator(Integer userIdCreator) {
		this.userIdCreator = userIdCreator;
	}

	public Integer getPostId() {
		return postId;
	}

	public void setPostId(Integer postId) {
		this.postId = postId;
	}

	public Comment() {
	}

	public Comment(Integer commentId, String commentText, Integer userIdCreator, Integer postId) {
		this.commentId = commentId;
		this.commentText = commentText;
		this.userIdCreator = userIdCreator;
		this.postId = postId;
	}

	public Comment(Integer commentId, String commentText, Integer postId) {
		this.commentId = commentId;
		this.commentText = commentText;
		this.postId = postId;
	}

	public Comment(Integer commentId, String commentText) {
		this.commentId = commentId;
		this.commentText = commentText;
	}

	public Comment(String commentText, Integer postId) {
		this.commentText = commentText;
		this.postId = postId;
	}

	public Comment(String commentText, Integer userIdCreator, Integer postId) {
		this.commentText = commentText;
		this.userIdCreator = userIdCreator;
		this.postId = postId;
	}

	@Override
	public String toString() {
		return "Comment{" +
				"commentId=" + commentId +
				", commentText='" + commentText + '\'' +
				", userIdCreator=" + userIdCreator +
				", postId=" + postId +
				'}';
	}
}
