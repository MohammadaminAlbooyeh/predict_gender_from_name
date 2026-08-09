package com.pfe.social.service;

import com.pfe.social.repository.FollowRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class FollowerLookupService {
  private final FollowRepository followRepository;

  public FollowerLookupService(FollowRepository followRepository) {
    this.followRepository = followRepository;
  }

  public List<Long> getFollowers(Long userId) {
    return followRepository.findByFolloweeId(userId).stream().map(f -> f.getFollowerId()).collect(Collectors.toList());
  }

  public List<Long> getFollowing(Long userId) {
    return followRepository.findByFollowerId(userId).stream().map(f -> f.getFolloweeId()).collect(Collectors.toList());
  }
}
