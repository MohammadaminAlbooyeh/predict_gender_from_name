package com.pfe.social.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.pfe.social.messaging.FollowEventProducer;
import com.pfe.social.model.entity.Follow;
import com.pfe.social.repository.FollowRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FollowServiceTest {

    @Mock
    private FollowRepository followRepository;

    @Mock
    private FollowerLookupService followerLookupService;

    @Mock
    private FollowEventProducer followEventProducer;

    private FollowService followService;

    @Test
    void followSavesNewFollowRelationshipAndPublishesEvent() {
        followService = new FollowService(followRepository, followerLookupService, followEventProducer);
        when(followRepository.save(any(Follow.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Follow result = followService.follow(1L, 2L);

        assertThat(result.getFollowerId()).isEqualTo(1L);
        assertThat(result.getFolloweeId()).isEqualTo(2L);
        verify(followRepository).save(any(Follow.class));
        verify(followEventProducer).publishFollowEvent(1L, 2L);
    }

    @Test
    void unfollowDeletesMatchingRelationshipAndPublishesEvent() {
        followService = new FollowService(followRepository, followerLookupService, followEventProducer);
        Follow follow = new Follow();
        follow.setFollowerId(1L);
        follow.setFolloweeId(2L);
        when(followRepository.findByFollowerId(1L)).thenReturn(List.of(follow));

        followService.unfollow(1L, 2L);

        verify(followRepository, times(1)).delete(follow);
        verify(followEventProducer).publishUnfollowEvent(1L, 2L);
    }

    @Test
    void unfollowPublishesEventEvenWhenNoMatch() {
        followService = new FollowService(followRepository, followerLookupService, followEventProducer);
        when(followRepository.findByFollowerId(1L)).thenReturn(List.of());

        followService.unfollow(1L, 2L);

        verify(followRepository, never()).delete(any(Follow.class));
        verify(followEventProducer).publishUnfollowEvent(1L, 2L);
    }

    @Test
    void followersDelegatesToLookupService() {
        followService = new FollowService(followRepository, followerLookupService, followEventProducer);
        when(followerLookupService.getFollowers(1L)).thenReturn(List.of(2L, 3L));

        assertThat(followService.followers(1L)).containsExactly(2L, 3L);
    }

    @Test
    void followingDelegatesToLookupService() {
        followService = new FollowService(followRepository, followerLookupService, followEventProducer);
        when(followerLookupService.getFollowing(1L)).thenReturn(List.of(4L));

        assertThat(followService.following(1L)).containsExactly(4L);
    }
}
