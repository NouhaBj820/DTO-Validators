package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "vehicule.idVehicule", target = "vehiculeId")
    @Mapping(source = "client.idClient", target = "clientId")
    ReservationDTO toDto(Reservation reservation);

    @Mapping(source = "vehiculeId", target = "vehicule.idVehicule")
    @Mapping(source = "clientId", target = "client.idClient")
    Reservation toEntity(ReservationDTO dto);

    List<ReservationDTO> toDtoList(List<Reservation> reservations);
}