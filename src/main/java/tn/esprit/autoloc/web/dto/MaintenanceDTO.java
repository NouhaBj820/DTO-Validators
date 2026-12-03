package tn.esprit.autoloc.web.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {
    private Long idMaintenance;
    private LocalDate dateMaintenance;
    private String description;
    private BigDecimal cout;
    private Long vehiculeId;   // seulement l'id du véhicule
}