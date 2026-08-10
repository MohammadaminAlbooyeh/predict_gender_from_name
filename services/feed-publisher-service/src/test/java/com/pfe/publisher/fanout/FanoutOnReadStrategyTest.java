package com.pfe.publisher.fanout;

import com.pfe.publisher.model.FanoutJob;
import com.pfe.publisher.repository.FanoutJobRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FanoutOnReadStrategyTest {

    @Mock
    private FanoutJobRepository fanoutJobRepository;

    @Test
    void fanoutCreatesPendingJob() {
        FanoutOnReadStrategy strategy = new FanoutOnReadStrategy(fanoutJobRepository);

        FanoutJob saved = new FanoutJob();
        saved.setId(1L);
        saved.setPostId(100L);
        saved.setAuthorId(50L);
        saved.setStatus(FanoutJob.Status.PENDING);
        when(fanoutJobRepository.save(org.mockito.ArgumentMatchers.any(FanoutJob.class))).thenReturn(saved);

        FanoutResult result = strategy.fanout(100L, 50L, List.of(1L, 2L));

        assertThat(result.isFanoutOnRead()).isTrue();
        assertThat(result.itemCount()).isEqualTo(0);
    }
}
