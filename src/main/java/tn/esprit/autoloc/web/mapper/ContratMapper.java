package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    ContratDTO toDto(Contrat contrat);

    Contrat toEntity(ContratDTO dto);

    List<ContratDTO> toDtoList(List<Contrat> contrats);
}