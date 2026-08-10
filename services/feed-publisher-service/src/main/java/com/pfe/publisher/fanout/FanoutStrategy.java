package com.pfe.publisher.fanout;

public interface FanoutStrategy {
    FanoutResult fanout(Long postId, Long authorId, Iterable<Long> followerIds);
}
