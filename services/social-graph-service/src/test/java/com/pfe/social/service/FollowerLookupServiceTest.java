package com.pfe.social.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.pfe.social.model.entity.Follow;
import com.pfe.social.repository.FollowRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FollowerLookupServiceTest {

    @Mock
    private FollowRepository followRepository;

    private FollowerLookupService followerLookupService;

    @Test
    void getFollowersMapsFolloweeMatchesToFollowerIds() {
        followerLookupService = new FollowerLookupService(followRepository);
        Follow follow = new Follow();
        follow.setFollowerId(2L);
        follow.setFolloweeId(1L);
        when(followRepository.findByFolloweeId(1L)).thenReturn(List.of(follow));

        assertThat(followerLookupService.getFollowers(1L)).containsExactly(2L);
    }

    @Test
    void getFollowingMapsFollowerMatchesToFolloweeIds() {
        followerLookupService = new FollowerLookupService(followRepository);
        Follow follow = new Follow();
        follow.setFollowerId(1L);
        follow.setFolloweeId(3L);
        when(followRepository.findByFollowerId(1L)).thenReturn(List.of(follow));

        assertThat(followerLookupService.getFollowing(1L)).containsExactly(3L);
    }
}
