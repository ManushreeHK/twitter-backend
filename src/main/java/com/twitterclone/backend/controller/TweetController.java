package com.twitterclone.backend.controller;

import com.twitterclone.backend.dto.TweetDto;
import com.twitterclone.backend.entity.Tweet;
import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.repository.TweetRepository;
import com.twitterclone.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tweets")
public class TweetController {

    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    public TweetController(TweetRepository tweetRepository, UserRepository userRepository) {
        this.tweetRepository = tweetRepository;
        this.userRepository = userRepository;
    }

    // ✅ GET all tweets
    @GetMapping
    public List<TweetDto> getAllTweets() {
        return tweetRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ GET tweet by ID
    @GetMapping("/{id}")
    public ResponseEntity<TweetDto> getTweetById(@PathVariable Long id) {
        return tweetRepository.findById(id)
                .map(tweet -> ResponseEntity.ok(mapToDto(tweet)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ GET tweets by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TweetDto>> getTweetsByUser(@PathVariable Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        List<TweetDto> tweets = tweetRepository.findAll().stream()
                .filter(tweet -> tweet.getUser() != null && tweet.getUser().getId().equals(userId))
                .map(this::mapToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(tweets);
    }

    // ✅ POST a new tweet
    @PostMapping
    public ResponseEntity<TweetDto> createTweet(@RequestBody TweetDto tweetDto) {
        if (tweetDto.getContent() == null || tweetDto.getUserId() == null) {
            return ResponseEntity.badRequest().build();
        }

        User user = userRepository.findById(tweetDto.getUserId()).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().build();
        }

        Tweet tweet = new Tweet();
        tweet.setContent(tweetDto.getContent());
        tweet.setUser(user);

        Tweet savedTweet = tweetRepository.save(tweet);
        return ResponseEntity.ok(mapToDto(savedTweet));
    }

    // ✅ PUT - update tweet
    @PutMapping("/{id}")
    public ResponseEntity<TweetDto> updateTweet(@PathVariable Long id, @RequestBody TweetDto tweetDto) {
        return tweetRepository.findById(id)
                .map(tweet -> {
                    tweet.setContent(tweetDto.getContent());
                    Tweet updatedTweet = tweetRepository.save(tweet);
                    return ResponseEntity.ok(mapToDto(updatedTweet));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ DELETE - delete tweet
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTweet(@PathVariable Long id) {
        if (!tweetRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        tweetRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Helper method to map Tweet -> TweetDto
    private TweetDto mapToDto(Tweet tweet) {
        return new TweetDto(
                tweet.getId(),
                tweet.getContent(),
                tweet.getUser() != null ? tweet.getUser().getUsername() : null,
                tweet.getUser() != null ? tweet.getUser().getEmail() : null,
                tweet.getUser() != null ? tweet.getUser().getId() : null
        );
    }
}
