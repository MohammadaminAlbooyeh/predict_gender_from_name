package com.pfe.social.repository;

import com.pfe.social.model.entity.Follow;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FollowRepository extends JpaRepository<Follow, Long> {
  List<Follow> findByFollowerId(Long followerId);
  List<Follow> findByFolloweeId(Long followeeId);
}
