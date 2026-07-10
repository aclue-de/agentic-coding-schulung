package de.rewe.marketbasket.api.mapper;

import de.rewe.marketbasket.api.contract.SlotReply;
import de.rewe.marketbasket.core.model.PickupSlot;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/** Model &rarr; Contract (Reply) for pickup slots (api layer). Read-only, so no request mapping. */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SlotContractMapper {

    SlotReply toReply(PickupSlot model);

    List<SlotReply> toReply(List<PickupSlot> models);
}
