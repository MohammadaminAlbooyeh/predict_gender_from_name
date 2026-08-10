from dataclasses import dataclass
from datetime import datetime
from typing import Optional
import json


@dataclass
class PostEvent:
    event_type: str
    post_id: int
    author_id: int
    content: str
    created_at: str

    @classmethod
    def from_kafka_message(cls, raw: bytes) -> "PostEvent":
        data = json.loads(raw.decode("utf-8"))
        return cls(
            event_type=data["eventType"],
            post_id=data["postId"],
            author_id=data["authorId"],
            content=data["content"],
            created_at=data["createdAt"],
        )


@dataclass
class FollowEvent:
    event_type: str
    follower_id: int
    followee_id: int
    timestamp: str

    @classmethod
    def from_kafka_message(cls, raw: bytes) -> "FollowEvent":
        data = json.loads(raw.decode("utf-8"))
        return cls(
            event_type=data["eventType"],
            follower_id=data["followerId"],
            followee_id=data["followeeId"],
            timestamp=data["timestamp"],
        )


@dataclass
class EngagementEvent:
    event_type: str
    post_id: int
    user_id: int
    timestamp: str

    @classmethod
    def from_kafka_message(cls, raw: bytes) -> "EngagementEvent":
        data = json.loads(raw.decode("utf-8"))
        return cls(
            event_type=data["eventType"],
            post_id=data["postId"],
            user_id=data["userId"],
            timestamp=data["timestamp"],
        )
