package de.rewe.marketbasket.core.catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.rewe.marketbasket.core.mapper.ProductMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

/** Unit test: the catalog service enforces a stable sort (field translation + id tie-breaker) and maps to domain. */
class CatalogServiceTest {

    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductMapper mapper = mock(ProductMapper.class);
    private final CatalogService service = new CatalogService(repository, mapper);

    private final ProductFilter noFilter = new ProductFilter(null, null, null, null, null, null, null);

    @Test
    void translates_sort_field_and_appends_id_tiebreaker() {
        when(repository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());

        service.find(noFilter, PageRequest.of(0, 20, Sort.by(Sort.Order.desc("price"))));

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        verify(repository).findAll(any(Specification.class), captor.capture());
        assertThat(captor.getValue().getSort().toList())
                .containsExactly(Sort.Order.desc("priceCents"), Sort.Order.asc("id"));
    }

    @Test
    void defaults_to_name_then_id_when_no_sort_given() {
        when(repository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());

        service.find(noFilter, PageRequest.of(0, 20));

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        verify(repository).findAll(any(Specification.class), captor.capture());
        assertThat(captor.getValue().getSort().toList())
                .containsExactly(Sort.Order.asc("nameSort"), Sort.Order.asc("id"));
    }

    @Test
    void translates_name_sort_to_the_german_sort_key() {
        when(repository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(Page.empty());

        service.find(noFilter, PageRequest.of(0, 20, Sort.by(Sort.Order.desc("name"))));

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        verify(repository).findAll(any(Specification.class), captor.capture());
        assertThat(captor.getValue().getSort().toList())
                .containsExactly(Sort.Order.desc("nameSort"), Sort.Order.asc("id"));
    }

    @Test
    void rejects_unknown_sort_field() {
        assertThatThrownBy(() -> service.find(noFilter, PageRequest.of(0, 20, Sort.by("bogus"))))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void maps_entities_to_domain_products() {
        ProductEntity entity = new ProductEntity();
        Product product = new Product(1L, "Brot", 200, "Backwaren", 7, List.of(), List.of());
        when(repository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(entity)));
        when(mapper.toModel(entity)).thenReturn(product);

        Page<Product> result = service.find(noFilter, PageRequest.of(0, 20));

        assertThat(result.getContent()).containsExactly(product);
    }
}
