package com.pfe.social.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.pfe.social.model.entity.Follow;
import com.pfe.social.service.FollowService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(FollowController.class)
class FollowControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FollowService followService;

    @Test
    void followReturns201() throws Exception {
        Follow follow = new Follow();
        follow.setFollowerId(1L);
        follow.setFolloweeId(2L);
        when(followService.follow(1L, 2L)).thenReturn(follow);

        mockMvc.perform(post("/follows/1/2"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.followerId").value(1))
                .andExpect(jsonPath("$.followeeId").value(2));
    }

    @Test
    void unfollowReturns204() throws Exception {
        mockMvc.perform(delete("/follows/1/2")).andExpect(status().isNoContent());
    }

    @Test
    void followersReturnsList() throws Exception {
        when(followService.followers(1L)).thenReturn(List.of(2L, 3L));

        mockMvc.perform(get("/follows/1/followers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(2))
                .andExpect(jsonPath("$[1]").value(3));
    }

    @Test
    void followingReturnsList() throws Exception {
        when(followService.following(1L)).thenReturn(List.of(4L));

        mockMvc.perform(get("/follows/1/following"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value(4));
    }
}
