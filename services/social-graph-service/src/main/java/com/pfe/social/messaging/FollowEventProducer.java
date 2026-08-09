package com.pfe.social.messaging;

import org.springframework.stereotype.Component;

@Component
public class FollowEventProducer {
  public void publishFollowEvent(Long followerId, Long followeeId) {
    // Placeholder for broker integration.
  }
}
