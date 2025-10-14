package com.twitterclone.backend.controller;

import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.service.FollowService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/follow")
public class FollowController {

    private final FollowService followService;

    public FollowController(FollowService followService) {
        this.followService = followService;
    }

    @PostMapping("/{followerId}/{followeeId}")
    public String followUser(@PathVariable Long followerId, @PathVariable Long followeeId) {
        return followService.followUser(followerId, followeeId);
    }

    @DeleteMapping("/{followerId}/{followeeId}")
    public String unfollowUser(@PathVariable Long followerId, @PathVariable Long followeeId) {
        return followService.unfollowUser(followerId, followeeId);
    }

    @GetMapping("/followers/{userId}")
    public Set<User> getFollowers(@PathVariable Long userId) {
        return followService.getFollowers(userId);
    }

    @GetMapping("/following/{userId}")
    public Set<User> getFollowing(@PathVariable Long userId) {
        return followService.getFollowing(userId);
    }
}