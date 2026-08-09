package com.pfe.post.controller;

import com.pfe.post.model.entity.Media;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/media")
public class MediaController {
  @GetMapping
  public List<Media> list() {
    return List.of();
  }
}
