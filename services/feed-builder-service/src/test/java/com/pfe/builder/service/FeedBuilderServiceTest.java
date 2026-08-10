package com.pfe.builder.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;

import com.pfe.builder.client.RankingServiceClient;
import com.pfe.builder.model.dto.FeedItemDTO;
import com.pfe.builder.model.dto.FeedResponse;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FeedBuilderServiceTest {

    @Mock
    private FeedCacheReader feedCacheReader;

    @Mock
    private RankingServiceClient rankingServiceClient;

    @Mock
    private CelebrityMergeService celebrityMergeService;

    @Test
    void getFeedReturnsCachedFeedWhenCacheExists() {
        FeedBuilderService feedBuilderService =
                new FeedBuilderService(feedCacheReader, rankingServiceClient, celebrityMergeService);

        when(feedCacheReader.hasCache(1L)).thenReturn(true);
        when(feedCacheReader.getFeedCache(1L, 0, 20))
                .thenReturn(List.of("{\"postId\":1}"));
        when(feedCacheReader.hasCache(1L)).thenReturn(true);

        FeedResponse response = feedBuilderService.getFeed(1L, 0, 20);

        assertThat(response.getUserId()).isEqualTo(1L);
        assertThat(response.getTotalCount()).isGreaterThanOrEqualTo(0);
    }

    @Test
    void getFeedFetchesFromRankingWhenCacheMissing() {
        FeedBuilderService feedBuilderService =
                new FeedBuilderService(feedCacheReader, rankingServiceClient, celebrityMergeService);

        when(feedCacheReader.hasCache(1L)).thenReturn(false);
        when(rankingServiceClient.getRankedPosts(1L, List.of())).thenReturn(List.of());
        when(celebrityMergeService.mergeWithCelebrityPosts(List.of(), List.of()))
                .thenReturn(List.of());

        FeedResponse response = feedBuilderService.getFeed(1L, 0, 20);

        assertThat(response.getUserId()).isEqualTo(1L);
    }
}
