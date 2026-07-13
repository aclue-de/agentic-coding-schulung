package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.ProductReply;
import de.rewe.marketbasket.api.contract.ProductRequest;
import de.rewe.marketbasket.api.mapper.ProductContractMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.core.service.ProductSearchService;
import de.rewe.marketbasket.core.service.ProductService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** REST endpoints under /api/products. Inherits CRUD from {@link AbstractController}; adds product name search. */
@RestController
@RequestMapping("/products")
public class ProductController extends AbstractController<Product, ProductRequest, ProductReply, Long> {

    private final ProductSearchService searchService;

    public ProductController(ProductService service, ProductContractMapper contractMapper,
                             ProductSearchService searchService) {
        super(service, contractMapper);
        this.searchService = searchService;
    }

    @GetMapping("/search")
    public List<ProductReply> search(@RequestParam("q") String query) {
        return contractMapper.toReply(searchService.search(query));
    }
}
