package com.pfe.post.messaging;

import static org.assertj.core.api.Assertions.assertThat;

import com.pfe.post.model.entity.Post;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.kafka.test.utils.KafkaTestUtils;

@EmbeddedKafka(partitions = 1, topics = { "post-events-test" })
class PostEventProducerTest {

    private static final String TOPIC = "post-events-test";

    private Consumer<String, PostEvent> consumer;
    private PostEventProducer postEventProducer;

    @BeforeEach
    void setUp(EmbeddedKafkaBroker broker) {
        Map<String, Object> producerProps = KafkaTestUtils.producerProps(broker);
        producerProps.put(org.apache.kafka.clients.producer.ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        ProducerFactory<String, PostEvent> producerFactory = new DefaultKafkaProducerFactory<>(producerProps);
        KafkaTemplate<String, PostEvent> kafkaTemplate = new KafkaTemplate<>(producerFactory);
        postEventProducer = new PostEventProducer(kafkaTemplate, TOPIC);

        Map<String, Object> consumerProps = KafkaTestUtils.consumerProps("post-events-test-group", "true", broker);
        consumerProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        consumerProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        consumerProps.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        DefaultKafkaConsumerFactory<String, PostEvent> consumerFactory = new DefaultKafkaConsumerFactory<>(
                consumerProps, new StringDeserializer(), new JsonDeserializer<>(PostEvent.class, false));
        consumer = consumerFactory.createConsumer();
        broker.consumeFromAnEmbeddedTopic(consumer, TOPIC);
    }

    @AfterEach
    void tearDown() {
        consumer.close();
    }

    @Test
    void publishSendsPostEventToKafka() {
        Post post = new Post();
        post.setId(1L);
        post.setAuthorId(2L);
        post.setContent("hello kafka");
        post.setCreatedAt(Instant.now());

        postEventProducer.publish(post);

        ConsumerRecord<String, PostEvent> record = KafkaTestUtils.getSingleRecord(consumer, TOPIC, Duration.ofSeconds(10));

        assertThat(record.key()).isEqualTo("1");
        assertThat(record.value().getEventType()).isEqualTo("POST_CREATED");
        assertThat(record.value().getPostId()).isEqualTo(1L);
        assertThat(record.value().getAuthorId()).isEqualTo(2L);
        assertThat(record.value().getContent()).isEqualTo("hello kafka");
    }
}
