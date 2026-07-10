package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Paged catalog result (api layer): the products on this page plus pagination metadata. */
public record ProductPageReply(
        List<ProductReply> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
