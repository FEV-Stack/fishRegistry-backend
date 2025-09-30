package com.example.fishapp.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class FishControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateAndFetchFish() throws Exception {
        String fishJson = """
            { "name": "Torsk", "species": "Gadus morhua", "length": 50, "weight": 2.0 }
        """;

        mockMvc.perform(post("/api/fish")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(fishJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Torsk"));

        mockMvc.perform(get("/api/fish"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Torsk"));
    }
}
