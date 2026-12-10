package tn.esprit.farahgharbissa1.Services;

import tn.esprit.farahgharbissa1.Domain.Agence;


import java.util.List;

public interface IAgenceServices {
    Agence addAgence(Agence agence);
    Agence getAgence(Long id);
    Agence updateAgence(Long id, Agence agence);
    void deleteAgence(Long id);
    List<Agence> getAll();
}
