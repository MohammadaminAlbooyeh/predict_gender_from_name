package com.pfe.post.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.pfe.post.messaging.PostEventProducer;
import com.pfe.post.model.entity.Post;
import com.pfe.post.repository.PostRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private PostEventProducer postEventProducer;

    private final PostValidationService validationService = new PostValidationService();

    private PostService postService;

    @Test
    void listPostsReturnsAllPosts() {
        postService = new PostService(postRepository, validationService, postEventProducer);
        Post post = new Post();
        when(postRepository.findAll()).thenReturn(List.of(post));

        assertThat(postService.listPosts()).containsExactly(post);
    }

    @Test
    void getPostThrowsWhenMissing() {
        postService = new PostService(postRepository, validationService, postEventProducer);
        when(postRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> postService.getPost(1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Post not found");
    }

    @Test
    void createPostValidatesSavesAndPublishesEvent() {
        postService = new PostService(postRepository, validationService, postEventProducer);
        Post post = new Post();
        post.setAuthorId(1L);
        post.setContent("hello");
        when(postRepository.save(post)).thenReturn(post);

        Post result = postService.createPost(post);

        assertThat(result).isEqualTo(post);
        verify(postRepository, times(1)).save(post);
        verify(postEventProducer, times(1)).publish(post);
    }

    @Test
    void createPostRejectsInvalidPostWithoutSaving() {
        postService = new PostService(postRepository, validationService, postEventProducer);
        Post post = new Post();
        post.setContent("hello");

        assertThatThrownBy(() -> postService.createPost(post))
                .isInstanceOf(IllegalArgumentException.class);

        verify(postRepository, never()).save(post);
        verify(postEventProducer, never()).publish(post);
    }
}
