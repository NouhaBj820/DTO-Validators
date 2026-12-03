package tn.esprit.autoloc.web.dto;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Long vehiculeId;   // seulement l'id du véhicule
    private Long clientId;     // seulement l'id du client
}