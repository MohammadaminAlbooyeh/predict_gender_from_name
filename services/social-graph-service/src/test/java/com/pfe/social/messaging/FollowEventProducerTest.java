package com.pfe.social.messaging;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.Map;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.producer.ProducerConfig;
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

@EmbeddedKafka(partitions = 1, topics = { "follow-events-test" })
class FollowEventProducerTest {

    private static final String TOPIC = "follow-events-test";

    private Consumer<String, FollowEvent> consumer;
    private FollowEventProducer followEventProducer;

    @BeforeEach
    void setUp(EmbeddedKafkaBroker broker) {
        Map<String, Object> producerProps = KafkaTestUtils.producerProps(broker);
        producerProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        ProducerFactory<String, FollowEvent> producerFactory = new DefaultKafkaProducerFactory<>(producerProps);
        KafkaTemplate<String, FollowEvent> kafkaTemplate = new KafkaTemplate<>(producerFactory);
        followEventProducer = new FollowEventProducer(kafkaTemplate, TOPIC);

        Map<String, Object> consumerProps = KafkaTestUtils.consumerProps("follow-events-test-group", "true", broker);
        consumerProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        consumerProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        consumerProps.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        DefaultKafkaConsumerFactory<String, FollowEvent> consumerFactory = new DefaultKafkaConsumerFactory<>(
                consumerProps, new StringDeserializer(), new JsonDeserializer<>(FollowEvent.class, false));
        consumer = consumerFactory.createConsumer();
        broker.consumeFromAnEmbeddedTopic(consumer, TOPIC);
    }

    @AfterEach
    void tearDown() {
        consumer.close();
    }

    @Test
    void publishFollowEventSendsToKafka() {
        followEventProducer.publishFollowEvent(1L, 2L);

        ConsumerRecord<String, FollowEvent> record = KafkaTestUtils.getSingleRecord(consumer, TOPIC, Duration.ofSeconds(10));

        assertThat(record.key()).isEqualTo("1");
        assertThat(record.value().getEventType()).isEqualTo("FOLLOWED");
        assertThat(record.value().getFollowerId()).isEqualTo(1L);
        assertThat(record.value().getFolloweeId()).isEqualTo(2L);
    }

    @Test
    void publishUnfollowEventSendsToKafka() {
        followEventProducer.publishUnfollowEvent(1L, 2L);

        ConsumerRecord<String, FollowEvent> record = KafkaTestUtils.getSingleRecord(consumer, TOPIC, Duration.ofSeconds(10));

        assertThat(record.value().getEventType()).isEqualTo("UNFOLLOWED");
    }
}
