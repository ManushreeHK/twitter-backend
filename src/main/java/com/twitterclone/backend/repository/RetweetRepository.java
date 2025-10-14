package com.twitterclone.backend.repository;

import com.twitterclone.backend.entity.Retweet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RetweetRepository extends JpaRepository<Retweet, Long> {}
