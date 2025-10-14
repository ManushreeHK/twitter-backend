package com.twitterclone.backend.dto;

import java.util.List;
import java.util.Map;

public class UserDto {
    private Long id;
    private String username;
    private String email;
    private List<Map<String, Object>> tweets;

    public UserDto() {
    }

    public UserDto(Long id, String username, String email, List<Map<String, Object>> tweets) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.tweets = tweets;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Map<String, Object>> getTweets() {
        return tweets;
    }

    public void setTweets(List<Map<String, Object>> tweets) {
        this.tweets = tweets;
    }
}