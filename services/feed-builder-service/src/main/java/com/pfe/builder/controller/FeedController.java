package com.pfe.builder.controller;

import com.pfe.builder.model.dto.FeedResponse;
import com.pfe.builder.service.FeedBuilderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feed")
public class FeedController {
    private final FeedBuilderService feedBuilderService;

    public FeedController(FeedBuilderService feedBuilderService) {
        this.feedBuilderService = feedBuilderService;
    }

    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public FeedResponse getFeed(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "20") int limit) {
        return feedBuilderService.getFeed(userId, offset, limit);
    }
}
