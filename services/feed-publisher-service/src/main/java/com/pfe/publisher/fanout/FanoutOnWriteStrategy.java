package com.pfe.publisher.fanout;

import com.pfe.publisher.service.FeedCacheWriter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FanoutOnWriteStrategy implements FanoutStrategy {
    private final FeedCacheWriter feedCacheWriter;

    public FanoutOnWriteStrategy(FeedCacheWriter feedCacheWriter) {
        this.feedCacheWriter = feedCacheWriter;
    }

    @Override
    public FanoutResult fanout(Long postId, Long authorId, Iterable<Long> followerIds) {
        List<Long> written = new ArrayList<>();
        for (Long followerId : followerIds) {
            feedCacheWriter.writeToFeed(followerId, postId);
            written.add(followerId);
        }
        return new FanoutResult(written.size(), false);
    }
}
