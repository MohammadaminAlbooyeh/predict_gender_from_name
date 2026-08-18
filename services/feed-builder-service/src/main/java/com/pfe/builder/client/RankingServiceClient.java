package com.pfe.builder.client;

import com.pfe.builder.model.dto.FeedItemDTO;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RankingServiceClient {
    private final RestClient restClient;

    public RankingServiceClient(@Value("${app.ranking-service-url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public List<FeedItemDTO> getRankedPosts(Long userId, List<Long> postIds) {
        String idsParam = String.join(",", postIds.stream().map(String::valueOf).toList());
        return restClient
                .get()
                .uri("/rank?userId={userId}&postIds={postIds}", userId, idsParam)
                .retrieve()
                .body(new ParameterizedTypeReference<List<FeedItemDTO>>() {});
    }
}
