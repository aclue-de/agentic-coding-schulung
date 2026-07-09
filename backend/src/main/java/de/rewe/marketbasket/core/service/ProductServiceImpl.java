package de.rewe.marketbasket.core.service;

import de.rewe.marketbasket.core.mapper.ProductMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import org.springframework.stereotype.Service;

/** Business logic for products. Inherits CRUD from {@link AbstractService}; domain-specific methods go here. */
@Service
public class ProductServiceImpl extends AbstractService<Product, ProductEntity, Long>
        implements ProductService {

    public ProductServiceImpl(ProductRepository repository, ProductMapper mapper) {
        super(repository, mapper);
    }
}
