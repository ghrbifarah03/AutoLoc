package tn.esprit.farahgharbissa1.Services;

import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;
import tn.esprit.farahgharbissa1.Domain.Vehicule;
import tn.esprit.farahgharbissa1.web.dto.VehiculeDTO;
import tn.esprit.farahgharbissa1.web.dto.VehiculeRequestDTO;
import tn.esprit.farahgharbissa1.web.dto.VehiculeResponseDTO;
import tn.esprit.farahgharbissa1.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Long id, Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAll();
    Vehicule assignToAgency(Long idVehicule, Long idAgence);
    Vehicule assignToEquipments(Long idVehicule, Long idEquipement);
    Vehicule unassignToAgency(Long idVehicule, Long idAgence);
    Vehicule unassignToEquipement(Long idVehicule, Long idEquipement);
    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);

    //VehiculeDTO toDTO(Vehicule vehicule); madech naamel conversion b yedi walet auto bel mapper



    List<Vehicule> getVehiculeParCategories(CategorieVehicule categorie);

    List<Vehicule> getVehiculeParCatAndTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<Vehicule> afficherVehiculesRéservées(String Email);

    //Plannification
    void Alert();

    //ATELIER
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
}
