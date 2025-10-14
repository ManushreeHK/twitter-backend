package com.twitterclone.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "retweets")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Retweet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who retweeted
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"tweets", "followers", "following"})
    private User user;

    // Original tweet
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tweet_id")
    @JsonIgnoreProperties({"user"})
    private Tweet tweet;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Retweet() {}

    public Retweet(User user, Tweet tweet) {
        this.user = user;
        this.tweet = tweet;
    }

    // Getters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public Tweet getTweet() { return tweet; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
