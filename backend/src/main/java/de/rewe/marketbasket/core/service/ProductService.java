package de.rewe.marketbasket.core.service;

import de.rewe.marketbasket.core.model.Product;

/** Product service contract. The api layer talks to this interface, never to the implementation. */
public interface ProductService extends CrudService<Product, Long> {
}
