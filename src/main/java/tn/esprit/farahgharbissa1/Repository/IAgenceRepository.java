package tn.esprit.farahgharbissa1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.farahgharbissa1.Domain.Agence;

import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence,Long> {

    Optional<Agence> findByNom(String nom);
}
