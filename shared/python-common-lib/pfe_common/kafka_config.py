from confluent_kafka import Consumer, Producer


class KafkaConfig:
    """Shared Kafka configuration constants."""

    TOPIC_POST_EVENTS = "post-events"
    TOPIC_FOLLOW_EVENTS = "follow-events"
    TOPIC_ENGAGEMENT_EVENTS = "engagement-events"
    TOPIC_MEDIA_EVENTS = "media-events"

    @staticmethod
    def producer_config(bootstrap_servers: str = "localhost:9092") -> dict:
        return {
            "bootstrap.servers": bootstrap_servers,
            "client.id": "pfe-producer",
        }

    @staticmethod
    def consumer_config(
        bootstrap_servers: str = "localhost:9092",
        group_id: str = "pfe-consumer",
    ) -> dict:
        return {
            "bootstrap.servers": bootstrap_servers,
            "group.id": group_id,
            "auto.offset.reset": "earliest",
            "enable.auto.commit": False,
        }


def create_producer(bootstrap_servers: str = "localhost:9092") -> Producer:
    return Producer(KafkaConfig.producer_config(bootstrap_servers))


def create_consumer(bootstrap_servers: str, group_id: str) -> Consumer:
    return Consumer(KafkaConfig.consumer_config(bootstrap_servers, group_id))
