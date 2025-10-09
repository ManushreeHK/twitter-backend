package com.twitterclone.backend;

import com.twitterclone.backend.entity.Tweet;
import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.repository.TweetRepository;
import com.twitterclone.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TwitterBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(TwitterBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner run(TweetRepository tweetRepository, UserRepository userRepository) {
        return args -> {
            User user = userRepository.findAll().stream().findFirst().orElse(null);
            if (user != null) {
                Tweet tweet = new Tweet("This is Manu’s first tweet!", user);
                tweetRepository.save(tweet);
                System.out.println("Tweet saved and linked with user!");
            } else {
                System.out.println("No user found with ID 1 — please check your DB.");
            }
        };
    }
}