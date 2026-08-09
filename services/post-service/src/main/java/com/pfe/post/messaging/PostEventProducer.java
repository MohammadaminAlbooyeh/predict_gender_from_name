package com.pfe.post.messaging;

import com.pfe.post.model.entity.Post;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PostEventProducer {
    private final KafkaTemplate<String, PostEvent> kafkaTemplate;
    private final String topic;

    public PostEventProducer(KafkaTemplate<String, PostEvent> kafkaTemplate,
                              @Value("${app.kafka.topics.post-events}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publish(Post post) {
        PostEvent event = new PostEvent("POST_CREATED", post.getId(), post.getAuthorId(),
                post.getContent(), post.getCreatedAt());
        kafkaTemplate.send(topic, String.valueOf(post.getId()), event);
    }
}
