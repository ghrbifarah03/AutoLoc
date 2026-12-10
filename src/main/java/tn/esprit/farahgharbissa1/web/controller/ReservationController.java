package tn.esprit.farahgharbissa1.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.farahgharbissa1.Domain.Reservation;
import tn.esprit.farahgharbissa1.Services.IReservationServices;

import java.time.LocalDate;
import java.util.List;
@Tag(name = "ReservationFarah", description = "Gestion : reservation")
@RestController
@RequiredArgsConstructor
@RequestMapping("reservations")
public class ReservationController {
    private final IReservationServices iReservationServices;

    @PostMapping("add")
    Reservation createReservation(@RequestBody Reservation reservation){
        return iReservationServices.addReservation(reservation);
    }

    @GetMapping("getParDate/{date}")
    List<Reservation> afficherReservationsParDate(@PathVariable LocalDate date){
        return iReservationServices.getResParDate(date);
    }
}
