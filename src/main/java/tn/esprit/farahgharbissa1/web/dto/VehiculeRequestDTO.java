package tn.esprit.farahgharbissa1.web.dto;

import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;

import java.math.BigDecimal;

public record VehiculeRequestDTO(String immatriculation,
                                 String marque,
                                 String modele,
                                 CategorieVehicule categorie,
                                 BigDecimal tarifJournalier,
                                 Long agenceId) {
}
