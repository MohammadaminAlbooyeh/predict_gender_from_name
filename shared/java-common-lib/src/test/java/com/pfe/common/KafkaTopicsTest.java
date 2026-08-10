package com.pfe.common;

import com.pfe.common.messaging.KafkaTopics;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class KafkaTopicsTest {

    @Test
    void topicNamesAreCorrect() {
        assertThat(KafkaTopics.POST_EVENTS).isEqualTo("post-events");
        assertThat(KafkaTopics.FOLLOW_EVENTS).isEqualTo("follow-events");
        assertThat(KafkaTopics.ENGAGEMENT_EVENTS).isEqualTo("engagement-events");
        assertThat(KafkaTopics.MEDIA_EVENTS).isEqualTo("media-events");
    }
}
