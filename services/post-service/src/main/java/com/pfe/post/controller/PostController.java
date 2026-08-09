package com.pfe.post.controller;

import com.pfe.post.model.entity.Post;
import com.pfe.post.service.PostService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/posts")
public class PostController {
  private final PostService postService;

  public PostController(PostService postService) { this.postService = postService; }

  @GetMapping
  public List<Post> list() { return postService.listPosts(); }

  @GetMapping("/{id}")
  public Post get(@PathVariable Long id) { return postService.getPost(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Post create(@RequestBody Post post) { return postService.createPost(post); }
}
