package tn.esprit.farahgharbissa1.Services;

import tn.esprit.farahgharbissa1.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationServices {
    Reservation addReservation(Reservation reservation);
    List<Reservation> getResParDate(LocalDate date);
}
