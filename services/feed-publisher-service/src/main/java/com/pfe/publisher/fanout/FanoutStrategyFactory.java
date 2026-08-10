package com.pfe.publisher.fanout;

import com.pfe.publisher.service.CelebrityThresholdService;
import org.springframework.stereotype.Component;

@Component
public class FanoutStrategyFactory {
    private final CelebrityThresholdService celebrityThresholdService;
    private final FanoutOnWriteStrategy fanoutOnWriteStrategy;
    private final FanoutOnReadStrategy fanoutOnReadStrategy;

    public FanoutStrategyFactory(CelebrityThresholdService celebrityThresholdService,
                                 FanoutOnWriteStrategy fanoutOnWriteStrategy,
                                 FanoutOnReadStrategy fanoutOnReadStrategy) {
        this.celebrityThresholdService = celebrityThresholdService;
        this.fanoutOnWriteStrategy = fanoutOnWriteStrategy;
        this.fanoutOnReadStrategy = fanoutOnReadStrategy;
    }

    public FanoutStrategy getStrategy(Long authorId) {
        if (celebrityThresholdService.isCelebrity(authorId)) {
            return fanoutOnWriteStrategy;
        }
        return fanoutOnReadStrategy;
    }
}
