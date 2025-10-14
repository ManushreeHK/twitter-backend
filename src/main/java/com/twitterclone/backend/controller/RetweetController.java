package com.twitterclone.backend.controller;

import com.twitterclone.backend.entity.Retweet;
import com.twitterclone.backend.entity.Tweet;
import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.repository.RetweetRepository;
import com.twitterclone.backend.repository.TweetRepository;
import com.twitterclone.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/retweets")
public class RetweetController {

    private final RetweetRepository retweetRepository;
    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    public RetweetController(RetweetRepository retweetRepository, TweetRepository tweetRepository, UserRepository userRepository) {
        this.retweetRepository = retweetRepository;
        this.tweetRepository = tweetRepository;
        this.userRepository = userRepository;
    }

    // ✅ POST - Retweet a tweet
    @PostMapping("/{userId}/{tweetId}")
    public ResponseEntity<?> retweet(@PathVariable Long userId, @PathVariable Long tweetId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Tweet> tweetOpt = tweetRepository.findById(tweetId);

        if (userOpt.isEmpty() || tweetOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("❌ User or Tweet not found!");
        }

        User user = userOpt.get();
        Tweet tweet = tweetOpt.get();

        // ✅ Prevent duplicate retweets by the same user
        boolean alreadyRetweeted = retweetRepository.findAll().stream()
                .anyMatch(r -> r.getUser().getId().equals(userId) && r.getTweet().getId().equals(tweetId));

        if (alreadyRetweeted) {
            return ResponseEntity.badRequest().body("⚠️ You already retweeted this tweet.");
        }

        Retweet retweet = new Retweet(user, tweet);
        retweetRepository.save(retweet);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "✅ Retweet successful!");
        response.put("retweeter", user.getUsername());
        response.put("tweetId", tweet.getId());
        response.put("tweetContent", tweet.getContent());
        response.put("originalAuthor", tweet.getUser().getUsername());
        response.put("createdAt", retweet.getCreatedAt());

        return ResponseEntity.ok(response);
    }

    // ✅ GET - All retweets summary
    @GetMapping
    public List<Map<String, Object>> getAllRetweets() {
        List<Map<String, Object>> response = new ArrayList<>();

        retweetRepository.findAll().forEach(retweet -> {
            Map<String, Object> data = new HashMap<>();
            data.put("retweetId", retweet.getId());
            data.put("retweeter", retweet.getUser().getUsername());
            data.put("tweetId", retweet.getTweet().getId());
            data.put("tweetContent", retweet.getTweet().getContent());
            data.put("originalAuthor", retweet.getTweet().getUser().getUsername());
            data.put("createdAt", retweet.getCreatedAt());

            response.add(data);
        });

        return response;
    }

    // ✅ DELETE /retweets/{userId}/{tweetId} - Undo a retweet
    @DeleteMapping("/{userId}/{tweetId}")
    public ResponseEntity<String> undoRetweet(@PathVariable Long userId, @PathVariable Long tweetId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Tweet> tweetOpt = tweetRepository.findById(tweetId);

        if (userOpt.isEmpty() || tweetOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("❌ Invalid user or tweet ID.");
        }

        User user = userOpt.get();
        Tweet tweet = tweetOpt.get();

        List<Retweet> existing = retweetRepository.findAll().stream()
                .filter(r -> r.getUser().equals(user) && r.getTweet().equals(tweet))
                .toList();

        if (existing.isEmpty()) {
            return ResponseEntity.badRequest().body("⚠️ You haven’t retweeted this tweet yet.");
        }

        existing.forEach(retweetRepository::delete);
        return ResponseEntity.ok("✅ Retweet undone successfully.");
    }

}
