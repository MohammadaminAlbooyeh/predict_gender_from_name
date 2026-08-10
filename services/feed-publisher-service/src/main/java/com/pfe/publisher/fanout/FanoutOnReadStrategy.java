package com.pfe.publisher.fanout;

import com.pfe.publisher.repository.FanoutJobRepository;
import com.pfe.publisher.model.FanoutJob;
import org.springframework.stereotype.Component;

@Component
public class FanoutOnReadStrategy implements FanoutStrategy {
    private final FanoutJobRepository fanoutJobRepository;

    public FanoutOnReadStrategy(FanoutJobRepository fanoutJobRepository) {
        this.fanoutJobRepository = fanoutJobRepository;
    }

    @Override
    public FanoutResult fanout(Long postId, Long authorId, Iterable<Long> followerIds) {
        FanoutJob job = new FanoutJob();
        job.setPostId(postId);
        job.setAuthorId(authorId);
        job.setStatus(FanoutJob.Status.PENDING);
        FanoutJob saved = fanoutJobRepository.save(job);
        return new FanoutResult(0, true);
    }
}
