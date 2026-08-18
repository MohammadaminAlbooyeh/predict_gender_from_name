package com.pfe.publisher.service;

import java.time.Duration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class FeedCacheWriter {
    private final StringRedisTemplate redisTemplate;
    private static final int FEED_TTL_SECONDS = 6 * 60 * 60;

    public FeedCacheWriter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void writeToFeed(Long userId, Long postId) {
        String key = "feed:" + userId;
        String score = String.valueOf(System.currentTimeMillis());
        redisTemplate.opsForZSet().add(key, String.valueOf(postId), Double.parseDouble(score));
        redisTemplate.opsForZSet().removeRangeByScore(key, 0, Double.NEGATIVE_INFINITY);
        redisTemplate.expire(key, Duration.ofSeconds(FEED_TTL_SECONDS));
    }
}
