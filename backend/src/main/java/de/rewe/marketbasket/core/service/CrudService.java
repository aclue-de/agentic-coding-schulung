package de.rewe.marketbasket.core.service;

import de.rewe.marketbasket.core.model.BaseModel;
import java.util.List;
import java.util.Optional;

/**
 * Generic CRUD contract at model level. This is the boundary the api layer depends on:
 * it exposes only models, so persistence types (entities) never leak up into the controllers.
 */
public interface CrudService<M extends BaseModel, ID> {

    List<M> findAll();

    Optional<M> findById(ID id);

    M create(M model);

    void deleteById(ID id);
}
