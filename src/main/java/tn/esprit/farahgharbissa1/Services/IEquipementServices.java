package tn.esprit.farahgharbissa1.Services;

import tn.esprit.farahgharbissa1.Domain.Equipement;

import java.util.List;

public interface IEquipementServices {
    Equipement addEquipement(Equipement equipement);
    Equipement getEquipement(Long id);
    Equipement updateEquipement(Long id, Equipement equipement);
    void deleteEquipement(Long id);
    List<Equipement> getAll();
}
