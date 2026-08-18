package com.pfe.builder.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pfe.builder.client.RankingServiceClient;
import com.pfe.builder.model.dto.FeedItemDTO;
import com.pfe.builder.model.dto.FeedResponse;
import java.util.List;
import java.util.Map;
import java.time.Instant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class FeedBuilderService {
    private final FeedCacheReader feedCacheReader;
    private final RankingServiceClient rankingServiceClient;
    private final CelebrityMergeService celebrityMergeService;
    private final ObjectMapper objectMapper;
    private final String followServiceUrl;
    private final String postServiceUrl;

    public FeedBuilderService(FeedCacheReader feedCacheReader,
                              RankingServiceClient rankingServiceClient,
                              CelebrityMergeService celebrityMergeService) {
        this(feedCacheReader, rankingServiceClient, celebrityMergeService,
             "http://localhost:8083", "http://localhost:8082", new ObjectMapper());
    }

    public FeedBuilderService(FeedCacheReader feedCacheReader,
                              RankingServiceClient rankingServiceClient,
                              CelebrityMergeService celebrityMergeService,
                              @Value("${app.follow-service-url}") String followServiceUrl,
                              @Value("${app.post-service-url}") String postServiceUrl,
                              ObjectMapper objectMapper) {
        this.feedCacheReader = feedCacheReader;
        this.rankingServiceClient = rankingServiceClient;
        this.celebrityMergeService = celebrityMergeService;
        this.followServiceUrl = followServiceUrl;
        this.postServiceUrl = postServiceUrl;
        this.objectMapper = objectMapper;
    }

    public FeedResponse getFeed(Long userId, int offset, int limit) {
        List<FeedItemDTO> items;
        int totalCount;

        if (feedCacheReader.hasCache(userId)) {
            List<String> cached = feedCacheReader.getFeedCache(userId, offset, limit);
            items = cached.stream()
                    .map(this::deserializeFeedItem)
                    .toList();
            totalCount = items.size();
        } else {
            List<Long> following = fetchFollowing(userId);
            List<FeedItemDTO> ranked = rankingServiceClient.getRankedPosts(userId, following);
            items = celebrityMergeService.mergeWithCelebrityPosts(ranked, getGlobalPosts());
            totalCount = items.size();
        }

        boolean hasMore = (offset + limit) < totalCount;
        return new FeedResponse(userId, items, totalCount, hasMore);
    }

    private List<Long> fetchFollowing(Long userId) {
        try {
            return RestClient.create()
                    .get()
                    .uri(followServiceUrl + "/follows/{userId}/following", userId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<Long>>() {});
        } catch (Exception e) {
            return List.of();
        }
    }

    private List<FeedItemDTO> getGlobalPosts() {
        try {
            List<Map<String, Object>> posts = RestClient.create()
                    .get()
                    .uri(postServiceUrl + "/posts")
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});
            if (posts == null) return List.of();
            return posts.stream()
                    .map(p -> new FeedItemDTO(
                            ((Number) p.get("id")).longValue(),
                            ((Number) p.get("authorId")).longValue(),
                            (String) p.get("content"),
                            Instant.parse((String) p.get("createdAt")),
                            null,
                            null))
                    .toList();
        } catch (Exception e) {
            return List.of();
        }
    }

    private FeedItemDTO deserializeFeedItem(String json) {
        try {
            return objectMapper.readValue(json, FeedItemDTO.class);
        } catch (Exception e) {
            return null;
        }
    }
}
