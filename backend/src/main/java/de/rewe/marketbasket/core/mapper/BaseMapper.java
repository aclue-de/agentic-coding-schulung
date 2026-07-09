package de.rewe.marketbasket.core.mapper;

import de.rewe.marketbasket.core.model.BaseModel;
import de.rewe.marketbasket.data.entity.BaseEntity;
import java.util.List;

/**
 * Entity &harr; Model, lives in the core layer next to the services that use it.
 * Concrete mappers extend this interface with their types; MapStruct generates the implementation.
 */
public interface BaseMapper<E extends BaseEntity, M extends BaseModel> {

    M toModel(E entity);

    E toEntity(M model);

    List<M> toModel(List<E> entities);
}
