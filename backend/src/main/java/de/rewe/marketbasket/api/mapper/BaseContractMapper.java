package de.rewe.marketbasket.api.mapper;

import de.rewe.marketbasket.api.contract.BaseReply;
import de.rewe.marketbasket.api.contract.BaseRequest;
import de.rewe.marketbasket.core.model.BaseModel;
import java.util.List;

/**
 * Model &harr; Contract (Request/Reply), lives in the api layer next to the controllers.
 * Concrete mappers extend this interface with their types; MapStruct generates the implementation.
 */
public interface BaseContractMapper<M extends BaseModel, Q extends BaseRequest, S extends BaseReply> {

    M toModel(Q request);

    S toReply(M model);

    List<S> toReply(List<M> models);
}
