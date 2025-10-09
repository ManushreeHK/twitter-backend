package com.twitterclone.backend.dto;

public class TweetDto {
    private Long id;
    private String content;
    private String username;
    private String email;
    private Long userId; // Added userId

    // Default constructor (needed for Jackson deserialization)
    public TweetDto() {}

    // Constructor with all fields
    public TweetDto(Long id, String content, String username, String email, Long userId) {
        this.id = id;
        this.content = content;
        this.username = username;
        this.email = email;
        this.userId = userId;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
