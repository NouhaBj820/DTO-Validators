package tn.esprit.autoloc.web.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {
    private Long idEquipement;
    private String nom;
    private String description;
    // ajoute ici les autres champs simples de ton entité Equipement
}