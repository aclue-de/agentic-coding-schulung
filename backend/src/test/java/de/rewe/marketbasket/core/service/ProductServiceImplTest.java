package de.rewe.marketbasket.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import de.rewe.marketbasket.core.mapper.ProductMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Unit test (Mockito) for the core service — verifies it delegates to repository + mapper. */
class ProductServiceImplTest {

    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductMapper mapper = mock(ProductMapper.class);
    private final ProductService service = new ProductServiceImpl(repository, mapper);

    @Test
    void create_maps_saves_and_maps_back() {
        Product input = new Product(null, "Bananen", 189, "Obst", 7, List.of("vegan"), List.of());
        ProductEntity toSave = new ProductEntity();
        ProductEntity saved = new ProductEntity();
        Product output = new Product(5L, "Bananen", 189, "Obst", 7, List.of("vegan"), List.of());
        when(mapper.toEntity(input)).thenReturn(toSave);
        when(repository.save(toSave)).thenReturn(saved);
        when(mapper.toModel(saved)).thenReturn(output);

        Product result = service.create(input);

        assertThat(result).isEqualTo(output);
    }
}
