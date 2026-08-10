package com.pfe.publisher.fanout;

import com.pfe.publisher.service.FeedCacheWriter;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FanoutOnWriteStrategyTest {

    @Mock
    private FeedCacheWriter feedCacheWriter;

    @Test
    void fanoutWritesToAllFollowers() {
        FanoutOnWriteStrategy strategy = new FanoutOnWriteStrategy(feedCacheWriter);
        List<Long> followers = List.of(1L, 2L, 3L);

        FanoutResult result = strategy.fanout(100L, 50L, followers);

        assertThat(result.itemCount()).isEqualTo(3);
        assertThat(result.isFanoutOnRead()).isFalse();
        verify(feedCacheWriter, times(3)).writeToFeed(org.mockito.ArgumentMatchers.anyLong(), org.mockito.ArgumentMatchers.eq(100L));
    }
}
