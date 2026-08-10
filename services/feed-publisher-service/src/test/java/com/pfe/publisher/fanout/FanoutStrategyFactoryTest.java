package com.pfe.publisher.fanout;

import com.pfe.publisher.model.FanoutJob;
import com.pfe.publisher.service.CelebrityThresholdService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FanoutStrategyFactoryTest {

    @Mock
    private CelebrityThresholdService celebrityThresholdService;

    @Mock
    private FanoutOnWriteStrategy fanoutOnWriteStrategy;

    @Mock
    private FanoutOnReadStrategy fanoutOnReadStrategy;

    @Test
    void returnsOnWriteStrategyForCelebrity() {
        FanoutStrategyFactory factory =
                new FanoutStrategyFactory(celebrityThresholdService, fanoutOnWriteStrategy, fanoutOnReadStrategy);
        when(celebrityThresholdService.isCelebrity(1L)).thenReturn(true);

        FanoutStrategy strategy = factory.getStrategy(1L);

        assertThat(strategy).isSameAs(fanoutOnWriteStrategy);
    }

    @Test
    void returnsOnReadStrategyForNonCelebrity() {
        FanoutStrategyFactory factory =
                new FanoutStrategyFactory(celebrityThresholdService, fanoutOnWriteStrategy, fanoutOnReadStrategy);
        when(celebrityThresholdService.isCelebrity(1L)).thenReturn(false);

        FanoutStrategy strategy = factory.getStrategy(1L);

        assertThat(strategy).isSameAs(fanoutOnReadStrategy);
    }
}
