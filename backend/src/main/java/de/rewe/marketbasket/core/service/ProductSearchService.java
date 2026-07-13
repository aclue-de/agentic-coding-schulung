package de.rewe.marketbasket.core.service;

import de.rewe.marketbasket.core.mapper.ProductMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.repository.ProductSearchRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Searches products by name. */
@Service
public class ProductSearchService {

    private final ProductSearchRepository searchRepository;
    private final ProductMapper mapper;

    public ProductSearchService(ProductSearchRepository searchRepository, ProductMapper mapper) {
        this.searchRepository = searchRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<Product> search(String text) {
        return mapper.toModel(searchRepository.searchByName(text));
    }
}
