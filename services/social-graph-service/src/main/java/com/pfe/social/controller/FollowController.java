package com.pfe.social.controller;

import com.pfe.social.model.entity.Follow;
import com.pfe.social.service.FollowService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/follows")
public class FollowController {
  private final FollowService followService;

  public FollowController(FollowService followService) { this.followService = followService; }

  @PostMapping("/{followerId}/{followeeId}")
  @ResponseStatus(HttpStatus.CREATED)
  public Follow follow(@PathVariable Long followerId, @PathVariable Long followeeId) {
    return followService.follow(followerId, followeeId);
  }

  @DeleteMapping("/{followerId}/{followeeId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void unfollow(@PathVariable Long followerId, @PathVariable Long followeeId) {
    followService.unfollow(followerId, followeeId);
  }

  @GetMapping("/{userId}/followers")
  public List<Long> followers(@PathVariable Long userId) { return followService.followers(userId); }

  @GetMapping("/{userId}/following")
  public List<Long> following(@PathVariable Long userId) { return followService.following(userId); }
}
