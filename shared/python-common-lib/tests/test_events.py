from pfe_common.kafka_config import KafkaConfig
from pfe_common.events import PostEvent, FollowEvent, EngagementEvent


def test_kafka_topics():
    assert KafkaConfig.TOPIC_POST_EVENTS == "post-events"
    assert KafkaConfig.TOPIC_FOLLOW_EVENTS == "follow-events"
    assert KafkaConfig.TOPIC_ENGAGEMENT_EVENTS == "engagement-events"


def test_producer_config():
    config = KafkaConfig.producer_config("localhost:9092")
    assert config["bootstrap.servers"] == "localhost:9092"
    assert config["client.id"] == "pfe-producer"


def test_consumer_config():
    config = KafkaConfig.consumer_config("localhost:9092", "test-group")
    assert config["bootstrap.servers"] == "localhost:9092"
    assert config["group.id"] == "test-group"
    assert config["auto.offset.reset"] == "earliest"
    assert config["enable.auto.commit"] is False


def test_post_event_from_kafka_message():
    raw = b'{"eventType":"POST_CREATED","postId":1,"authorId":2,"content":"hello","createdAt":"2024-01-01T00:00:00Z"}'
    event = PostEvent.from_kafka_message(raw)
    assert event.event_type == "POST_CREATED"
    assert event.post_id == 1
    assert event.author_id == 2
    assert event.content == "hello"


def test_follow_event_from_kafka_message():
    raw = b'{"eventType":"FOLLOWED","followerId":1,"followeeId":2,"timestamp":"2024-01-01T00:00:00Z"}'
    event = FollowEvent.from_kafka_message(raw)
    assert event.event_type == "FOLLOWED"
    assert event.follower_id == 1
    assert event.followee_id == 2


def test_engagement_event_from_kafka_message():
    raw = b'{"eventType":"LIKED","postId":1,"userId":2,"timestamp":"2024-01-01T00:00:00Z"}'
    event = EngagementEvent.from_kafka_message(raw)
    assert event.event_type == "LIKED"
    assert event.post_id == 1
    assert event.user_id == 2
