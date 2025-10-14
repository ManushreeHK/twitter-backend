package com.twitterclone.backend.controller;

import com.twitterclone.backend.dto.UserDto;
import com.twitterclone.backend.entity.User;
import com.twitterclone.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ✅ GET all users
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUsers().stream()
                .map(u -> new UserDto(
                        u.getId(),
                        u.getUsername(),
                        u.getEmail(),
                        u.getTweets().stream().map(t -> {
                            Map<String, Object> tweetMap = new HashMap<>();
                            tweetMap.put("id", t.getId());
                            tweetMap.put("content", t.getContent());
                            return tweetMap;
                        }).collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // ✅ GET user by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) return ResponseEntity.notFound().build();

        UserDto dto = new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getTweets().stream().map(t -> {
                    Map<String, Object> tweetMap = new HashMap<>();
                    tweetMap.put("id", t.getId());
                    tweetMap.put("content", t.getContent());
                    return tweetMap;
                }).collect(Collectors.toList())
        );

        return ResponseEntity.ok(dto);
    }

    // ✅ CREATE new user
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody User user) {
        User saved = userService.saveUser(user);
        UserDto dto = new UserDto(saved.getId(), saved.getUsername(), saved.getEmail(), List.of());
        return ResponseEntity.ok(dto);
    }

    // ✅ FOLLOW user
    @PostMapping("/{userId}/follow/{targetId}")
    public ResponseEntity<String> followUser(@PathVariable Long userId, @PathVariable Long targetId) {
        boolean success = userService.followUser(userId, targetId);
        return success
                ? ResponseEntity.ok("User " + userId + " now follows user " + targetId)
                : ResponseEntity.badRequest().body("Follow operation failed.");
    }

    // ✅ UNFOLLOW user
    @PostMapping("/{userId}/unfollow/{targetId}")
    public ResponseEntity<String> unfollowUser(@PathVariable Long userId, @PathVariable Long targetId) {
        boolean success = userService.unfollowUser(userId, targetId);
        return success
                ? ResponseEntity.ok("User " + userId + " unfollowed user " + targetId)
                : ResponseEntity.badRequest().body("Unfollow operation failed.");
    }

    // ✅ GET followers
    @GetMapping("/{userId}/followers")
    public ResponseEntity<List<UserDto>> getFollowers(@PathVariable Long userId) {
        List<UserDto> followers = userService.getFollowers(userId).stream()
                .map(f -> new UserDto(f.getId(), f.getUsername(), f.getEmail(), List.of()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(followers);
    }

    // ✅ GET following
    @GetMapping("/{userId}/following")
    public ResponseEntity<List<UserDto>> getFollowing(@PathVariable Long userId) {
        List<UserDto> following = userService.getFollowing(userId).stream()
                .map(f -> new UserDto(f.getId(), f.getUsername(), f.getEmail(), List.of()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(following);
    }
}
