package com.pfe.social.service;

import com.pfe.social.messaging.FollowEventProducer;
import com.pfe.social.model.entity.Follow;
import com.pfe.social.repository.FollowRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FollowService {
  private final FollowRepository followRepository;
  private final FollowerLookupService followerLookupService;
  private final FollowEventProducer followEventProducer;

  public FollowService(FollowRepository followRepository, FollowerLookupService followerLookupService,
      FollowEventProducer followEventProducer) {
    this.followRepository = followRepository;
    this.followerLookupService = followerLookupService;
    this.followEventProducer = followEventProducer;
  }

  public Follow follow(Long followerId, Long followeeId) {
    Follow follow = new Follow();
    follow.setFollowerId(followerId);
    follow.setFolloweeId(followeeId);
    Follow saved = followRepository.save(follow);
    followEventProducer.publishFollowEvent(followerId, followeeId);
    return saved;
  }

  public void unfollow(Long followerId, Long followeeId) {
    followRepository.findByFollowerId(followerId).stream()
        .filter(f -> followeeId.equals(f.getFolloweeId()))
        .findFirst()
        .ifPresent(followRepository::delete);
    followEventProducer.publishUnfollowEvent(followerId, followeeId);
  }

  public List<Long> followers(Long userId) { return followerLookupService.getFollowers(userId); }
  public List<Long> following(Long userId) { return followerLookupService.getFollowing(userId); }
}
