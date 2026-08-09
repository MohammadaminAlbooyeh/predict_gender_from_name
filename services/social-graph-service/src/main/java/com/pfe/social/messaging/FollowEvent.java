package com.pfe.social.messaging;

import java.time.Instant;

public class FollowEvent {
    private String eventType;
    private Long followerId;
    private Long followeeId;
    private Instant timestamp;

    public FollowEvent() {
    }

    public FollowEvent(String eventType, Long followerId, Long followeeId, Instant timestamp) {
        this.eventType = eventType;
        this.followerId = followerId;
        this.followeeId = followeeId;
        this.timestamp = timestamp;
    }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public Long getFollowerId() { return followerId; }
    public void setFollowerId(Long followerId) { this.followerId = followerId; }
    public Long getFolloweeId() { return followeeId; }
    public void setFolloweeId(Long followeeId) { this.followeeId = followeeId; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
