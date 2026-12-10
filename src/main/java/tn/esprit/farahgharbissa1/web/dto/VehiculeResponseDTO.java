package tn.esprit.farahgharbissa1.web.dto;

import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;
import tn.esprit.farahgharbissa1.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(Long id,
                                  String immatriculation,
                                  String marque,
                                  String modele,
                                  CategorieVehicule categorie,
                                  BigDecimal tarifJournalier,
                                  StatutVehicule statut,
                                  String nomAgence,
                                  List<String> libellesEquipements) {
}
