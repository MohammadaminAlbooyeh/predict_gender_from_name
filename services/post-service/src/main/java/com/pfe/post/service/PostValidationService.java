package com.pfe.post.service;

import com.pfe.post.model.entity.Post;
import org.springframework.stereotype.Service;

@Service
public class PostValidationService {
  public void validate(Post post) {
    if (post.getAuthorId() == null) throw new IllegalArgumentException("authorId is required");
    if (post.getContent() == null || post.getContent().isBlank()) throw new IllegalArgumentException("content is required");
  }
}
