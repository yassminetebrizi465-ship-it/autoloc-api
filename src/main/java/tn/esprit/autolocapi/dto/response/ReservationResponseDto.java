
package tn.esprit.autolocapi.dto.response;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.autolocapi.domain.StatutReservation;

import java.time.LocalDate;

@Getter
@Setter
public class ReservationResponseDto {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    private String nomClient;
    private String prenomClient;

    private String marque;
    private String modele;
    private String immatriculation;
}
