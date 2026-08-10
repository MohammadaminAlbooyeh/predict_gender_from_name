package com.pfe.publisher.repository;

import com.pfe.publisher.model.FanoutJob;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FanoutJobRepository extends JpaRepository<FanoutJob, Long> {
    List<FanoutJob> findByStatus(FanoutJob.Status status);
}
