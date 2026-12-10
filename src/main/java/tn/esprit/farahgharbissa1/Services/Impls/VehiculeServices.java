package tn.esprit.farahgharbissa1.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.farahgharbissa1.Domain.Agence;
import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;
import tn.esprit.farahgharbissa1.Domain.Equipement;
import tn.esprit.farahgharbissa1.Domain.Vehicule;
import tn.esprit.farahgharbissa1.Repository.IAgenceRepository;
import tn.esprit.farahgharbissa1.Repository.IEquipementRepository;
import tn.esprit.farahgharbissa1.Repository.IVehiculeRepository;
import tn.esprit.farahgharbissa1.Services.IVehiculeServices;
import tn.esprit.farahgharbissa1.web.dto.VehiculeRequestDTO;
import tn.esprit.farahgharbissa1.web.dto.VehiculeResponseDTO;
import tn.esprit.farahgharbissa1.web.dto.VehiculeResumeDTO;
import tn.esprit.farahgharbissa1.web.exception.ResourceNotFoundException;
import tn.esprit.farahgharbissa1.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {
    private final IVehiculeRepository iVehiculRepo; // final pour t'obliger de te rappeler de requiredarg..
    private final IAgenceRepository iAgenceRepo;
    private final IEquipementRepository iEquipementRepo;
    private final VehiculeMapper VehiculeMapper;

    @Override
     public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculRepo.save(vehicule);
    }

//kont nestaamelha ki makenech aandi DTO
//    @Override
//     public Vehicule getVehicule(Long id) {
//        return iVehiculRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
//    }



    @Override
     public Vehicule updateVehicule(Long id, Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return iVehiculRepo.save(vehicule);
    }

    @Override
     public void deleteVehicule(Long id) {

        iVehiculRepo.deleteById(id);
    }

    @Override
     public List<Vehicule> getAll() {

        return iVehiculRepo.findAll();
    }

    @Override
    public Vehicule assignToAgency(Long idVehicule, Long idAgence) {
        //Vehicule vehicule = getVehicule(idVehicule); // ki kona maghir DTO
        Vehicule vehicule = iVehiculRepo.findById(idVehicule).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        Agence agence = iAgenceRepo.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("Agence not found"));
        //affectation
        vehicule.setAgence(agence);
        return iVehiculRepo.save(vehicule);
    }

    @Override
    public Vehicule assignToEquipments(Long idVehicule, Long idEquipement) {
        //Vehicule vehicule = getVehicule(idVehicule);
        Vehicule vehicule = iVehiculRepo.findById(idVehicule).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        Equipement equipement = iEquipementRepo.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("Equipement not found"));
        //affectation
        vehicule.getEquipements().add(equipement); //add pour les liste
        return iVehiculRepo.save(vehicule);
    }

    @Override
    public Vehicule unassignToAgency(Long idVehicule, Long idAgence) {
        //Vehicule vehicule = getVehicule(idVehicule);
        Vehicule vehicule = iVehiculRepo.findById(idVehicule).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        Agence agence = iAgenceRepo.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("Agence not found"));
        //affectation
        vehicule.setAgence(null);
        return iVehiculRepo.save(vehicule);
    }

    @Override
    public Vehicule unassignToEquipement(Long idVehicule, Long idEquipement) {
        //Vehicule vehicule = getVehicule(idVehicule);
        Vehicule vehicule = iVehiculRepo.findById(idVehicule).orElseThrow(()-> new EntityNotFoundException("vehicule not found"));
        Equipement equipement = iEquipementRepo.findById(idEquipement).orElseThrow(()-> new EntityNotFoundException("Equipement not found"));
        //affectation
        vehicule.getEquipements().remove(equipement); //remove pour les liste
        return iVehiculRepo.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = iAgenceRepo.findById(idAgence).orElseThrow(()-> new EntityNotFoundException("Agency not found"));
        vehicule.setAgence(agence);
        return iVehiculRepo.save(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculeParCategories(CategorieVehicule categorie) {
        return iVehiculRepo.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculeParCatAndTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculRepo.findByCategorieAndTarifJournalierBetween(categorie,min,max);
    }

    public List<Vehicule> afficherVehiculesRéservées(String Email) {
        return iVehiculRepo.afficherVehiculesRéservées(Email);
    }

    //@Scheduled(fixedRate = 60000) //maaneha une méthode plannifiée (périodique) 60000ms heya 1 minute
    //Scheduled(fixedDelay = 60000) voir cours
    @Scheduled(cron = "0 12 11 * * THU")
    //lezmek taamel enable fel classe main
    @Override
    public void Alert() {
        //System.out.println(""); SonarQube : Maintenabilité
        log.info("Alerte planifiée!");
    }



//    @Override
//    public VehiculeDTO toDTO(Vehicule vehicule) {
//        VehiculeDTO vehiculeDTO = new VehiculeDTO();
//        vehiculeDTO.setImmatriculation(vehicule.getImmatriculation());
//        vehiculeDTO.setMarque(vehicule.getMarque());
//        vehiculeDTO.setModel(vehicule.getModel());
//        vehiculeDTO.setCategorie(vehicule.getCategorie());
//        vehiculeDTO.setTarifJournalier(vehicule.getTarifJournalier());
//        vehiculeDTO.setStatut(vehicule.getStatut());
//        if(vehicule.getAgence() != null)  { // ken vehicule ma aandhech agence maghir ma yaffichi nom snn ken ma hatitech la condition yaffichi null
//            vehiculeDTO.setNomAgence(vehicule.getAgence().getNom());
//        }
//        return vehiculeDTO;
//    }

    //ATELIER
    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = iVehiculRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + id));
        return VehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return VehiculeMapper.toResumeDtoList(iVehiculRepo.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        Vehicule vehicule = VehiculeMapper.toEntity(dto);
        Agence agence = iAgenceRepo.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + dto.agenceId()));
        vehicule.setAgence(agence);
        return VehiculeMapper.toDto(iVehiculRepo.save(vehicule));
    }
}
