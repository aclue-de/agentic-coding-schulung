package de.rewe.marketbasket.api.mapper;

import de.rewe.marketbasket.api.contract.ReservationReply;
import de.rewe.marketbasket.core.model.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

/** Model &rarr; Contract (Reply) for reservations (api layer). */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReservationContractMapper {

    ReservationReply toReply(Reservation model);
}
