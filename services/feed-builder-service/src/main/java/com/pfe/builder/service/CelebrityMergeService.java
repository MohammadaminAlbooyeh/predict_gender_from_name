package com.pfe.builder.service;

import com.pfe.builder.model.dto.FeedItemDTO;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;

@Service
public class CelebrityMergeService {

    private static final double CELEBRITY_BOOST = 1.5;

    public List<FeedItemDTO> mergeWithCelebrityPosts(List<FeedItemDTO> userFeed,
                                                     List<FeedItemDTO> globalPosts) {
        return Stream.concat(userFeed.stream(), globalPosts.stream())
                .peek(item -> {
                    if (item.getScore() != null) {
                        item.setScore(item.getScore() * CELEBRITY_BOOST);
                    }
                })
                .sorted(Comparator.comparing(FeedItemDTO::getCreatedAt).reversed())
                .toList();
    }
}
