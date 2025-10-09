package com.twitterclone.backend.dto;

public class TweetRequest {
    private Long userId;
    private String content;

    public TweetRequest() {}

    public TweetRequest(Long userId, String content) {
        this.userId = userId;
        this.content = content;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}