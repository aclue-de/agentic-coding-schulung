package de.rewe.marketbasket.core.mapper;

import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/** Entity &harr; Model for Product. MapStruct generates the implementation. */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper extends BaseMapper<ProductEntity, Product> {
}
