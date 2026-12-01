package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {
    AgenceDTO toDto(Agence agence);
    Agence fromDto(AgenceDTO dto);

    List<AgenceDTO> toDtoList(List<Agence> agence);
    List<Agence> fromDtoList(List<AgenceDTO> dto);

}
