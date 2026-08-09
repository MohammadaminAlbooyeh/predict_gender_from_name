package com.pfe.social.service;

import com.pfe.social.model.entity.Follow;
import com.pfe.social.repository.FollowRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FollowService {
  private final FollowRepository followRepository;
  private final FollowerLookupService followerLookupService;

  public FollowService(FollowRepository followRepository, FollowerLookupService followerLookupService) {
    this.followRepository = followRepository;
    this.followerLookupService = followerLookupService;
  }

  public Follow follow(Long followerId, Long followeeId) {
    Follow follow = new Follow();
    follow.setFollowerId(followerId);
    follow.setFolloweeId(followeeId);
    return followRepository.save(follow);
  }

  public void unfollow(Long followerId, Long followeeId) {
    followRepository.findByFollowerId(followerId).stream()
        .filter(f -> followeeId.equals(f.getFolloweeId()))
        .findFirst()
        .ifPresent(followRepository::delete);
  }

  public List<Long> followers(Long userId) { return followerLookupService.getFollowers(userId); }
  public List<Long> following(Long userId) { return followerLookupService.getFollowing(userId); }
}
