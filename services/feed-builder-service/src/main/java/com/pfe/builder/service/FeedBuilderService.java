package com.pfe.builder.service;

import com.pfe.builder.client.RankingServiceClient;
import com.pfe.builder.model.dto.FeedItemDTO;
import com.pfe.builder.model.dto.FeedResponse;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FeedBuilderService {
    private final FeedCacheReader feedCacheReader;
    private final RankingServiceClient rankingServiceClient;
    private final CelebrityMergeService celebrityMergeService;

    public FeedBuilderService(FeedCacheReader feedCacheReader,
                              RankingServiceClient rankingServiceClient,
                              CelebrityMergeService celebrityMergeService) {
        this.feedCacheReader = feedCacheReader;
        this.rankingServiceClient = rankingServiceClient;
        this.celebrityMergeService = celebrityMergeService;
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
        return List.of();
    }

    private List<FeedItemDTO> getGlobalPosts() {
        return List.of();
    }

    private FeedItemDTO deserializeFeedItem(String json) {
        return null;
    }
}
