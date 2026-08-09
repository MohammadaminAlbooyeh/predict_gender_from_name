package com.pfe.social.messaging;

import java.time.Instant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class FollowEventProducer {
    private final KafkaTemplate<String, FollowEvent> kafkaTemplate;
    private final String topic;

    public FollowEventProducer(KafkaTemplate<String, FollowEvent> kafkaTemplate,
                                @Value("${app.kafka.topics.follow-events}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publishFollowEvent(Long followerId, Long followeeId) {
        FollowEvent event = new FollowEvent("FOLLOWED", followerId, followeeId, Instant.now());
        kafkaTemplate.send(topic, String.valueOf(followerId), event);
    }

    public void publishUnfollowEvent(Long followerId, Long followeeId) {
        FollowEvent event = new FollowEvent("UNFOLLOWED", followerId, followeeId, Instant.now());
        kafkaTemplate.send(topic, String.valueOf(followerId), event);
    }
}
