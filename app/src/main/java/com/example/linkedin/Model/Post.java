package com.example.linkedin.Model;

public class Post {
    private Integer postId;
    private Integer userIdCreator;
    private String textContent;
    private Integer multimediaId;

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public Integer getMultimediaId() {
        return multimediaId;
    }

    public void setMultimediaId(Integer multimediaId) {
        this.multimediaId = multimediaId;
    }

    public Integer getUserIdCreator() {
        return userIdCreator;
    }

    public void setUserIdCreator(Integer userIdCreator) {
        this.userIdCreator = userIdCreator;
    }

    public Post() {
    }

    public Post(String textContent, Integer userIdCreator) {
        this.userIdCreator = userIdCreator;
        this.textContent = textContent;
    }

    public Post(String textContent, Integer multimediaId, Integer userIdCreator) {
        this.userIdCreator = userIdCreator;
        this.multimediaId = multimediaId;
        this.textContent = textContent;
    }

    public Post(Integer postId, Integer userIdCreator, String textContent, Integer multimediaId) {
        this.postId = postId;
        this.userIdCreator = userIdCreator;
        this.multimediaId = multimediaId;
        this.textContent = textContent;

    }

    @Override
    public String toString() {
        return "Post{" +
                "postId=" + postId +
                ", userIdCreator=" + userIdCreator +
                ", textContent='" + textContent + '\'' +
                ", multimediaId=" + multimediaId +
                '}';
    }
}
