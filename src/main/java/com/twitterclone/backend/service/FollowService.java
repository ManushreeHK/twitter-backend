package com.twitterclone.backend.service;

import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class FollowService {

    private final UserRepository userRepository;

    public FollowService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String followUser(Long followerId, Long followeeId) {
        if (followerId.equals(followeeId)) {
            return "❌ You cannot follow yourself!";
        }

        Optional<User> followerOpt = userRepository.findById(followerId);
        Optional<User> followeeOpt = userRepository.findById(followeeId);

        if (followerOpt.isPresent() && followeeOpt.isPresent()) {
            User follower = followerOpt.get();
            User followee = followeeOpt.get();

            followee.getFollowers().add(follower);
            follower.getFollowing().add(followee);

            userRepository.save(follower);
            userRepository.save(followee);

            return "✅ " + follower.getUsername() + " now follows " + followee.getUsername();
        } else {
            return "❌ User not found!";
        }
    }

    public String unfollowUser(Long followerId, Long followeeId) {
        Optional<User> followerOpt = userRepository.findById(followerId);
        Optional<User> followeeOpt = userRepository.findById(followeeId);

        if (followerOpt.isPresent() && followeeOpt.isPresent()) {
            User follower = followerOpt.get();
            User followee = followeeOpt.get();

            followee.getFollowers().remove(follower);
            follower.getFollowing().remove(followee);

            userRepository.save(follower);
            userRepository.save(followee);

            return "🚫 " + follower.getUsername() + " unfollowed " + followee.getUsername();
        } else {
            return "❌ User not found!";
        }
    }

    public Set<User> getFollowers(Long userId) {
        return userRepository.findById(userId)
                .map(User::getFollowers)
                .orElse(null);
    }

    public Set<User> getFollowing(Long userId) {
        return userRepository.findById(userId)
                .map(User::getFollowing)
                .orElse(null);
    }
}