package tn.esprit.farahgharbissa1.web.dto;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;
import tn.esprit.farahgharbissa1.Domain.StatutVehicule;

import java.math.BigDecimal;
@Getter
@Setter
public class VehiculeDTO {

    private String immatriculation;
    private String marque;
    private String model;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    private String nomAgence;
}
