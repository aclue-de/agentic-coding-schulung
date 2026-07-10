package de.rewe.marketbasket.api.controller;

import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.rewe.marketbasket.core.checkout.CheckoutService;
import de.rewe.marketbasket.core.checkout.LinePrice;
import de.rewe.marketbasket.core.checkout.Quote;
import de.rewe.marketbasket.core.checkout.VatGroup;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Web slice test (@WebMvcTest) for the api layer — the endpoint returns the service's quote. */
@WebMvcTest(CheckoutController.class)
class CheckoutControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CheckoutService checkoutService;

    @Test
    void quote_returns_total_from_service() throws Exception {
        when(checkoutService.quote(anyMap())).thenReturn(new Quote(
                List.of(new LinePrice(1L, 3, 300L, 900L, 5, 90L, 810L, 19)),
                List.of(new VatGroup(19, 129)), 900L, 90L, 810L));
        when(checkoutService.minimumOrderCents()).thenReturn(1000L);

        mockMvc.perform(post("/checkout/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"items\":[{\"productId\":1,\"quantity\":3}]}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subtotalCents").value(900))
                .andExpect(jsonPath("$.discountCents").value(90))
                .andExpect(jsonPath("$.totalCents").value(810))
                .andExpect(jsonPath("$.minOrderCents").value(1000))
                .andExpect(jsonPath("$.lines[0].grossCents").value(900))
                .andExpect(jsonPath("$.lines[0].discountPercent").value(5))
                .andExpect(jsonPath("$.lines[0].payableCents").value(810))
                .andExpect(jsonPath("$.lines[0].vatRatePercent").value(19))
                .andExpect(jsonPath("$.vatGroups[0].ratePercent").value(19))
                .andExpect(jsonPath("$.vatGroups[0].vatCents").value(129));
    }
}
