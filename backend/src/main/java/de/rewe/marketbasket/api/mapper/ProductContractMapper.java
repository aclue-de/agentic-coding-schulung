package de.rewe.marketbasket.api.mapper;

import de.rewe.marketbasket.api.contract.OfferReply;
import de.rewe.marketbasket.api.contract.ProductFilterRequest;
import de.rewe.marketbasket.api.contract.ProductReply;
import de.rewe.marketbasket.api.contract.ProductRequest;
import de.rewe.marketbasket.core.catalog.ProductFilter;
import de.rewe.marketbasket.core.model.Offer;
import de.rewe.marketbasket.core.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/** Model &harr; Contract (Request/Reply) for Product (incl. its offers). MapStruct generates the implementation. */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductContractMapper extends BaseContractMapper<Product, ProductRequest, ProductReply> {

    OfferReply toReply(Offer offer);

    ProductFilter toFilter(ProductFilterRequest request);
}
