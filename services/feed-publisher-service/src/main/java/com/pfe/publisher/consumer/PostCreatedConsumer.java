package com.pfe.publisher.consumer;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pfe.publisher.fanout.FanoutStrategyFactory;
import java.util.List;
import java.util.Map;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class PostCreatedConsumer {
    private final FanoutStrategyFactory fanoutStrategyFactory;
    private final ObjectMapper objectMapper;
    private final String socialGraphServiceUrl;

    public PostCreatedConsumer(FanoutStrategyFactory fanoutStrategyFactory,
                               ObjectMapper objectMapper,
                               @Value("${app.social-graph-service-url}") String socialGraphServiceUrl) {
        this.fanoutStrategyFactory = fanoutStrategyFactory;
        this.objectMapper = objectMapper;
        this.socialGraphServiceUrl = socialGraphServiceUrl;
    }

    @KafkaListener(topics = "${app.kafka.topics.post-events:post-events}")
    public void handlePostCreated(@Payload String record, ConsumerRecord<String, String> consumerRecord) {
        try {
            Map<String, Object> event = objectMapper.readValue(record, new TypeReference<>() {});
            String eventType = (String) event.get("eventType");
            if ("POST_CREATED".equals(eventType)) {
                Long postId = Long.valueOf(event.get("postId").toString());
                Long authorId = Long.valueOf(event.get("authorId").toString());

                List<Long> followerIds = fetchFollowerIds(authorId);
                fanoutStrategyFactory.getStrategy(authorId)
                        .fanout(postId, authorId, followerIds);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to process post event", e);
        }
    }

    private List<Long> fetchFollowerIds(Long authorId) {
        try {
            return org.springframework.web.client.RestClient.create()
                    .get()
                    .uri(socialGraphServiceUrl + "/follows/{authorId}/followers", authorId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<Long>>() {});
        } catch (Exception e) {
            return List.of();
        }
    }
}
