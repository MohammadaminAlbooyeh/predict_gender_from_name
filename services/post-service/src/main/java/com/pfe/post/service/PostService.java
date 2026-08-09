package com.pfe.post.service;

import com.pfe.post.messaging.PostEventProducer;
import com.pfe.post.model.entity.Post;
import com.pfe.post.repository.PostRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PostService {
  private final PostRepository postRepository;
  private final PostValidationService validationService;
  private final PostEventProducer postEventProducer;

  public PostService(PostRepository postRepository, PostValidationService validationService, PostEventProducer postEventProducer) {
    this.postRepository = postRepository;
    this.validationService = validationService;
    this.postEventProducer = postEventProducer;
  }

  public List<Post> listPosts() { return postRepository.findAll(); }
  public Post getPost(Long id) { return postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Post not found")); }
  public Post createPost(Post post) {
    validationService.validate(post);
    Post saved = postRepository.save(post);
    postEventProducer.publish(saved);
    return saved;
  }
}
