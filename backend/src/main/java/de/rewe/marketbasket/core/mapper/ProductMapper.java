package de.rewe.marketbasket.core.mapper;

import de.rewe.marketbasket.core.model.Offer;
import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.OfferEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

/** Entity &harr; Model for Product (incl. its offers). MapStruct generates the implementation. */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper extends BaseMapper<ProductEntity, Product> {

    Offer toOffer(OfferEntity entity);

    // Offers are owned/managed on their own (seed + relationship), not created via product mapping.
    @Override
    @Mapping(target = "offers", ignore = true)
    ProductEntity toEntity(Product model);
}
