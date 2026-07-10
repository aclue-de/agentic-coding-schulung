package de.rewe.marketbasket.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/** Full-stack integration test for the catalog query: real controller + service + specs + seeded H2, no mocks. */
@SpringBootTest
@AutoConfigureMockMvc
class ProductCatalogIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void filters_seeded_products_by_category_end_to_end() throws Exception {
        mockMvc.perform(get("/products").param("category", "Getränke").param("size", "50"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].category").value("Getränke"))
                .andExpect(jsonPath("$.totalElements").isNumber())
                .andExpect(jsonPath("$.page").value(0));
    }

    @Test
    void search_stays_injection_safe_end_to_end() throws Exception {
        // If the search were string-concatenated, "' OR '1'='1" could match everything; parameterized => 0.
        mockMvc.perform(get("/products").param("q", "' OR '1'='1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(0));
    }
}
