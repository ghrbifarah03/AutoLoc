package tn.esprit.farahgharbissa1.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.farahgharbissa1.Domain.Equipement;
import tn.esprit.farahgharbissa1.Repository.IAgenceRepository;
import tn.esprit.farahgharbissa1.Repository.IEquipementRepository;
import tn.esprit.farahgharbissa1.Services.IEquipementServices;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EquipementServices implements IEquipementServices {
    private final IEquipementRepository iEquipementRepo;
    @Override
    public Equipement addEquipement(Equipement equipement) {
        return  iEquipementRepo.save(equipement);
    }

    @Override
    public Equipement getEquipement(Long id) {
        return null;
    }

    @Override
    public Equipement updateEquipement(Long id, Equipement equipement) {
        return null;
    }

    @Override
    public void deleteEquipement(Long id) {

    }

    @Override
    public List<Equipement> getAll() {
        return List.of();
    }
}
