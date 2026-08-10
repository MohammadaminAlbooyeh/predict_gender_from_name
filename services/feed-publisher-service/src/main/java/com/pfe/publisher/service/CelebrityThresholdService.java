package com.pfe.publisher.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class CelebrityThresholdService {
    private final RestClient restClient;
    private final int celebrityThreshold;

    public CelebrityThresholdService(
            @Value("${app.social-graph-service-url}") String baseUrl,
            @Value("${app.celebrity-threshold:1000}") int celebrityThreshold) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
        this.celebrityThreshold = celebrityThreshold;
    }

    public boolean isCelebrity(Long userId) {
        String uri = "/follows/{userId}/followers";
        Integer followerCount = restClient
                .get()
                .uri(uri, userId)
                .retrieve()
                .body(Integer.class);
        return followerCount != null && followerCount >= celebrityThreshold;
    }
}
