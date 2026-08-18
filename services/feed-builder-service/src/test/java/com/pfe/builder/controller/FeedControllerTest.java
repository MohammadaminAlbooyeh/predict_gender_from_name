package com.pfe.builder.client;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = com.pfe.builder.controller.FeedController.class)
class FeedControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private com.pfe.builder.service.FeedBuilderService feedBuilderService;

    @Test
    void getFeedReturns200() throws Exception {
        when(feedBuilderService.getFeed(1L, 0, 20))
                .thenReturn(new com.pfe.builder.model.dto.FeedResponse(
                        1L, List.of(), 0, false));

        mockMvc.perform(get("/feed/1"))
                .andExpect(status().isOk());
    }

    @Test
    void getFeedWithParamsReturns200() throws Exception {
        when(feedBuilderService.getFeed(1L, 10, 5))
                .thenReturn(new com.pfe.builder.model.dto.FeedResponse(
                        1L, List.of(), 0, false));

        mockMvc.perform(get("/feed/1?offset=10&limit=5"))
                .andExpect(status().isOk());
    }
}
