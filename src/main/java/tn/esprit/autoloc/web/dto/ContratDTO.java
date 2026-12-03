package tn.esprit.autoloc.web.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {
    private Long idContrat;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal montantTotal;
}