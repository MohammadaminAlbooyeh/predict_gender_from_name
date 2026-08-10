package com.pfe.builder.model.dto;

import java.time.Instant;

public class FeedItemDTO {
    private Long postId;
    private Long authorId;
    private String content;
    private Instant createdAt;
    private Double score;
    private String recommendationSource;

    public FeedItemDTO() {
    }

    public FeedItemDTO(Long postId, Long authorId, String content, Instant createdAt,
                       Double score, String recommendationSource) {
        this.postId = postId;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = createdAt;
        this.score = score;
        this.recommendationSource = recommendationSource;
    }

    public Long getPostId() { return postId; }
    public void setPostId(Long postId) { this.postId = postId; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getRecommendationSource() { return recommendationSource; }
    public void setRecommendationSource(String recommendationSource) { this.recommendationSource = recommendationSource; }
}
