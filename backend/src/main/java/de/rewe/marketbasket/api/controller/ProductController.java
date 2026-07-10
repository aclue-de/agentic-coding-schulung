package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.ProductFilterRequest;
import de.rewe.marketbasket.api.contract.ProductPageReply;
import de.rewe.marketbasket.api.contract.ProductReply;
import de.rewe.marketbasket.api.contract.ProductRequest;
import de.rewe.marketbasket.api.mapper.ProductContractMapper;
import de.rewe.marketbasket.core.catalog.CatalogService;
import de.rewe.marketbasket.core.catalog.ProductFilter;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.core.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints under /api/products. {@code GET /products} is the catalog query (filter/sort/paginate);
 * findById/create/delete come from {@link AbstractController}.
 */
@RestController
@RequestMapping("/products")
public class ProductController extends AbstractController<Product, ProductRequest, ProductReply, Long> {

    private static final int MAX_PAGE_SIZE = 100;

    private final CatalogService catalogService;
    private final ProductContractMapper productContractMapper;

    public ProductController(ProductService service, ProductContractMapper contractMapper,
                             CatalogService catalogService) {
        super(service, contractMapper);
        this.catalogService = catalogService;
        this.productContractMapper = contractMapper;
    }

    @GetMapping
    public ProductPageReply products(ProductFilterRequest filter, Pageable pageable) {
        ProductFilter productFilter = productContractMapper.toFilter(filter);
        Page<Product> page = catalogService.find(productFilter, clampSize(pageable));
        return new ProductPageReply(
                productContractMapper.toReply(page.getContent()),
                page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    private static Pageable clampSize(Pageable pageable) {
        if (pageable.getPageSize() <= MAX_PAGE_SIZE) {
            return pageable;
        }
        return PageRequest.of(pageable.getPageNumber(), MAX_PAGE_SIZE, pageable.getSort());
    }
}
