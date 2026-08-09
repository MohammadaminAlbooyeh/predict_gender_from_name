package com.pfe.post.service;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.pfe.post.model.entity.Post;
import org.junit.jupiter.api.Test;

class PostValidationServiceTest {

    private final PostValidationService validationService = new PostValidationService();

    @Test
    void throwsWhenAuthorIdMissing() {
        Post post = new Post();
        post.setContent("hello");

        assertThatThrownBy(() -> validationService.validate(post))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("authorId is required");
    }

    @Test
    void throwsWhenContentBlank() {
        Post post = new Post();
        post.setAuthorId(1L);
        post.setContent("   ");

        assertThatThrownBy(() -> validationService.validate(post))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("content is required");
    }

    @Test
    void passesForValidPost() {
        Post post = new Post();
        post.setAuthorId(1L);
        post.setContent("hello world");

        assertThatCode(() -> validationService.validate(post)).doesNotThrowAnyException();
    }
}
