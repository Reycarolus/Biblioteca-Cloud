package com.example.biblioteca.controller;


import com.example.biblioteca.service.SocioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SocioController.class)
class SocioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SocioService socioService;

    @Test
    void getAll_debeRetornar200() throws Exception {
        when(socioService.getAllSocios()).thenReturn(List.of());
        mockMvc.perform(get("/api/socios"))
                .andExpect(status().isOk());
    }
}
