package com.orderflow.infrastructure.adapter.in.web;

import com.orderflow.application.port.in.GetSystemInfoUseCase;
import com.orderflow.domain.model.SystemHealthSnapshot;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SystemInfoController.class)
class SystemInfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GetSystemInfoUseCase getSystemInfoUseCase;

    @Test
    void shouldReturnSystemInfoFromUseCase() throws Exception {
        given(getSystemInfoUseCase.getSystemInfo())
                .willReturn(new SystemHealthSnapshot("orderflow-ai", "UP", "25.0.1", "hexagonal"));

        mockMvc.perform(get("/api/v1/system/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.service").value("orderflow-ai"))
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.architecture").value("hexagonal"))
                .andExpect(jsonPath("$.javaVersion").value("25.0.1"));
    }
}
