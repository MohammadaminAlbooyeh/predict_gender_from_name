package com.pfe.builder.model.dto;

import java.util.List;

public class FeedResponse {
    private Long userId;
    private List<FeedItemDTO> items;
    private int totalCount;
    private boolean hasMore;

    public FeedResponse() {
    }

    public FeedResponse(Long userId, List<FeedItemDTO> items, int totalCount, boolean hasMore) {
        this.userId = userId;
        this.items = items;
        this.totalCount = totalCount;
        this.hasMore = hasMore;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<FeedItemDTO> getItems() { return items; }
    public void setItems(List<FeedItemDTO> items) { this.items = items; }
    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }
    public boolean isHasMore() { return hasMore; }
    public void setHasMore(boolean hasMore) { this.hasMore = hasMore; }
}
