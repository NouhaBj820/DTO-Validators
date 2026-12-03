package tn.esprit.autoloc.web.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private String poste;
    private Long agenceId;   // seulement l'id de l'agence
}