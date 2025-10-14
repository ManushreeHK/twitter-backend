package com.twitterclone.backend.service;

import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // ✅ Save (create) a user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // ✅ Follow another user
    public boolean followUser(Long userId, Long targetId) {
        if (Objects.equals(userId, targetId)) return false;

        Optional<User> followerOpt = userRepository.findById(userId);
        Optional<User> targetOpt = userRepository.findById(targetId);

        if (followerOpt.isEmpty() || targetOpt.isEmpty()) return false;

        User follower = followerOpt.get();
        User target = targetOpt.get();

        // Prevent duplicates
        if (follower.getFollowing().contains(target)) return false;

        follower.getFollowing().add(target);
        target.getFollowers().add(follower);

        userRepository.save(follower);
        userRepository.save(target);
        return true;
    }

    // ✅ Unfollow a user
    public boolean unfollowUser(Long userId, Long targetId) {
        Optional<User> followerOpt = userRepository.findById(userId);
        Optional<User> targetOpt = userRepository.findById(targetId);

        if (followerOpt.isEmpty() || targetOpt.isEmpty()) return false;

        User follower = followerOpt.get();
        User target = targetOpt.get();

        follower.getFollowing().remove(target);
        target.getFollowers().remove(follower);

        userRepository.save(follower);
        userRepository.save(target);
        return true;
    }

    // ✅ Get followers of a user
    public Set<User> getFollowers(Long userId) {
        return userRepository.findById(userId)
                .map(User::getFollowers)
                .orElse(Collections.emptySet());
    }

    // ✅ Get following of a user
    public Set<User> getFollowing(Long userId) {
        return userRepository.findById(userId)
                .map(User::getFollowing)
                .orElse(Collections.emptySet());
    }
}
