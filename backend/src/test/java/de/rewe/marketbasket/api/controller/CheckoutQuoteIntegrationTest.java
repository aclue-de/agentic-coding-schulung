package de.rewe.marketbasket.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Full-stack integration test: real controller + service + calculators + seeded H2, NO mocks. Closes the
 * gap that let a runtime 500 pass the mocked slice tests (finding F5).
 */
@SpringBootTest
@AutoConfigureMockMvc
class CheckoutQuoteIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void quotes_a_seeded_product_end_to_end() throws Exception {
        // Product 1 is the first seeded item (Bio-Vollkornbrot, 7 %).
        mockMvc.perform(post("/checkout/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\":[{\"productId\":1,\"quantity\":3}]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCents").isNumber())
                .andExpect(jsonPath("$.lines[0].vatRatePercent").value(7))
                .andExpect(jsonPath("$.vatGroups[0].ratePercent").value(7));
    }
}
