package com.pfe.post.controller;

import com.pfe.post.model.entity.Media;
import com.pfe.post.service.PostService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/media")
public class MediaController {
  private final PostService postService;

  public MediaController(PostService postService) {
    this.postService = postService;
  }

  @GetMapping
  public List<Media> list() {
    return postService.listPosts().stream()
        .flatMap(post -> post.getMedia().stream())
        .toList();
  }
}
