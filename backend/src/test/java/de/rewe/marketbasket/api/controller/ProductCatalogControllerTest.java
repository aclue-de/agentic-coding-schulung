package de.rewe.marketbasket.api.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.rewe.marketbasket.api.contract.ProductReply;
import de.rewe.marketbasket.api.mapper.ProductContractMapper;
import de.rewe.marketbasket.core.catalog.CatalogService;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.core.service.ProductService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.MockMvc;

/** Web slice test for the catalog endpoint: page envelope, size clamp, 400 on an invalid query. */
@WebMvcTest(ProductController.class)
class ProductCatalogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CatalogService catalogService;

    @MockBean
    private ProductService productService;

    @MockBean
    private ProductContractMapper productContractMapper;

    @Test
    void returns_page_envelope() throws Exception {
        Product product = new Product(1L, "Brot", 200, "Backwaren", 7, List.of(), List.of());
        Page<Product> page = new PageImpl<>(List.of(product), PageRequest.of(0, 20), 1);
        when(catalogService.find(any(), any())).thenReturn(page);
        when(productContractMapper.toReply(anyList()))
                .thenReturn(List.of(new ProductReply(1L, "Brot", 200, "Backwaren", 7, List.of(), List.of())));

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Brot"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(20))
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.totalPages").value(1));
    }

    @Test
    void clamps_page_size_to_the_maximum() throws Exception {
        when(catalogService.find(any(), any())).thenReturn(Page.empty());
        when(productContractMapper.toReply(anyList())).thenReturn(List.of());

        mockMvc.perform(get("/products").param("size", "1000")).andExpect(status().isOk());

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        verify(catalogService).find(any(), captor.capture());
        assertThat(captor.getValue().getPageSize()).isEqualTo(100);
    }

    @Test
    void unknown_sort_field_yields_400() throws Exception {
        when(catalogService.find(any(), any()))
                .thenThrow(new IllegalArgumentException("Unknown sort field: bogus"));

        mockMvc.perform(get("/products").param("sort", "bogus,asc")).andExpect(status().isBadRequest());
    }
}
