package tn.esprit.farahgharbissa1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.farahgharbissa1.Domain.Equipement;

public interface IEquipementRepository extends JpaRepository<Equipement,Long> {
}
