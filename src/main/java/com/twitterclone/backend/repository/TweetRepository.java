package com.twitterclone.backend.repository;

import com.twitterclone.backend.entity.Tweet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TweetRepository extends JpaRepository<Tweet, Long> {

    // Fetch all tweets with their user to avoid lazy loading issues
    @Query("SELECT t FROM Tweet t JOIN FETCH t.user")
    List<Tweet> findAllWithUser();
}
