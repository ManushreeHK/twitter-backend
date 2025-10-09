package com.twitterclone.backend.service;

import com.twitterclone.backend.dto.TweetDto;
import com.twitterclone.backend.entity.Tweet;
import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.repository.TweetRepository;
import com.twitterclone.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class TweetService {

    private final TweetRepository tweetRepository;
    private final UserRepository userRepository;

    public TweetService(TweetRepository tweetRepository, UserRepository userRepository) {
        this.tweetRepository = tweetRepository;
        this.userRepository = userRepository;
    }

    public TweetDto createTweet(TweetDto tweetDto) {
        if (tweetDto.getUserId() == null || tweetDto.getContent() == null) {
            throw new IllegalArgumentException("userId and content are required");
        }

        User user = userRepository.findById(tweetDto.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + tweetDto.getUserId()));

        Tweet tweet = new Tweet();
        tweet.setContent(tweetDto.getContent());
        tweet.setUser(user);

        Tweet savedTweet = tweetRepository.save(tweet);

        return new TweetDto(
                savedTweet.getId(),
                savedTweet.getContent(),
                user.getUsername(),
                user.getEmail(),
                user.getId() // add userId to TweetDto
        );
    }
}
