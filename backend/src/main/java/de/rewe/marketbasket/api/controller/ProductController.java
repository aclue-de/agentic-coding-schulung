package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.ProductReply;
import de.rewe.marketbasket.api.contract.ProductRequest;
import de.rewe.marketbasket.api.mapper.ProductContractMapper;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.core.service.ProductService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** REST endpoints under /api/products. Inherits CRUD from {@link AbstractController}; only delegates to the service. */
@RestController
@RequestMapping("/products")
public class ProductController extends AbstractController<Product, ProductRequest, ProductReply, Long> {

    public ProductController(ProductService service, ProductContractMapper contractMapper) {
        super(service, contractMapper);
    }
}
