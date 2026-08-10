package com.pfe.builder.service;

import java.util.List;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

@Service
public class FeedCacheReader {
    private final StringRedisTemplate redisTemplate;

    public FeedCacheReader(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public List<String> getFeedCache(Long userId, int offset, int limit) {
        String key = "feed:" + userId;
        return redisTemplate.opsForZSet()
                .reverseRange(key, offset, offset + limit - 1)
                .stream().toList();
    }

    public boolean hasCache(Long userId) {
        String key = "feed:" + userId;
        Long size = redisTemplate.opsForZSet().zCard(key);
        return size != null && size > 0;
    }
}
