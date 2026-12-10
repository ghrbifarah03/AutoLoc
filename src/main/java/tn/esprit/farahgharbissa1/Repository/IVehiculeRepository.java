package tn.esprit.farahgharbissa1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.farahgharbissa1.Domain.CategorieVehicule;
import tn.esprit.farahgharbissa1.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {
    //get by categorie
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    //get by categorie et tarif journalier najem nhotha AND ou bien _
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    //@Query("SELECT v FROM Vehicule v join v.reservations res join res.client c where c.email=:Email")
    //List<Vehicule> afficherVehiculesRéservées(String Email);

    //version optimisée
    @Query("SELECT v " +
            "FROM Vehicule v " +
            "join v.reservations res " +
            "where res.client.email=:Email")
    List<Vehicule> afficherVehiculesRéservées(String Email);
}
