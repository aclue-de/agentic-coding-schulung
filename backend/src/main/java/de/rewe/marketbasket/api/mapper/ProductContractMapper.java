package de.rewe.marketbasket.api.mapper;

import de.rewe.marketbasket.api.contract.ProductReply;
import de.rewe.marketbasket.api.contract.ProductRequest;
import de.rewe.marketbasket.core.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/** Model &harr; Contract (Request/Reply) for Product. MapStruct generates the implementation. */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductContractMapper extends BaseContractMapper<Product, ProductRequest, ProductReply> {
}
