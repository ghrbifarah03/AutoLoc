package tn.esprit.farahgharbissa1.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.farahgharbissa1.Domain.Agence;
import tn.esprit.farahgharbissa1.Repository.IAgenceRepository;
import tn.esprit.farahgharbissa1.Services.IAgenceServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServices implements IAgenceServices {
    private final IAgenceRepository iAgenceRepo;
    @Override
    public Agence addAgence(Agence agence) {
        return iAgenceRepo.save(agence);
    }

    @Override
    public Agence getAgence(Long id) {
        return iAgenceRepo.findById(id).orElseThrow(()->new EntityNotFoundException("agence not found"));
    }

    @Override
    public Agence updateAgence(Long id, Agence agence) {
        agence.setIdAgence(id);
        return iAgenceRepo.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        iAgenceRepo.deleteById(id);
    }

    @Override
    public List<Agence> getAll() {
        return iAgenceRepo.findAll();
    }
}
