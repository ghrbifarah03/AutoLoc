package tn.esprit.farahgharbissa1.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springdoc.core.converters.ResponseSupportConverter;
import org.springframework.stereotype.Service;
import tn.esprit.farahgharbissa1.Domain.Reservation;
import tn.esprit.farahgharbissa1.Repository.IReservationRepository;
import tn.esprit.farahgharbissa1.Services.IReservationServices;

import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationServices {
    private final IReservationRepository iReservationRepo;
    private final ResponseSupportConverter responseSupportConverter;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return  iReservationRepo.save(reservation);
    }

    @Override
    public List<Reservation> getResParDate(LocalDate date) {
        return iReservationRepo.afficherlesReservationsParDate(date);
    }
}
