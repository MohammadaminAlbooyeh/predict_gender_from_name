package com.pfe.post.messaging;

import com.pfe.post.model.entity.Post;
import org.springframework.stereotype.Component;

@Component
public class PostEventProducer {
  public void publish(Post post) {
    // Placeholder for broker integration.
  }
}
