package com.pfe.common.messaging;

import java.time.Instant;

public class PostEvent {
    private String eventType;
    private Long postId;
    private Long authorId;
    private String content;
    private Instant createdAt;

    public PostEvent() {
    }

    public PostEvent(String eventType, Long postId, Long authorId, String content, Instant createdAt) {
        this.eventType = eventType;
        this.postId = postId;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
