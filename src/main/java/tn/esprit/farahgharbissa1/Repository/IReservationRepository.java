package tn.esprit.farahgharbissa1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.farahgharbissa1.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClientEmail(String email);

    //JPQL // tsameha eli theb mayhemech l Majuscule
    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :d ")
    List<Reservation> afficherlesReservationsParDate(@Param("d") LocalDate date);
}
