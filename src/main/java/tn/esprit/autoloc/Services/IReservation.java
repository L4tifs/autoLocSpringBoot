
package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Domain.Reservation;
import tn.esprit.autoloc.Dto.ReservationResponseDto;

import java.util.List;

public interface IReservation {

    Reservation addReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    void deleteReservation(Long id);

    List<ReservationResponseDto> getAllReservations();

    Reservation getReservationById(Long id);

    List<ReservationResponseDto> getReservationsByClient(Long idClient);

    // ===== Atelier JPQL =====
    List<Object[]> countReservationsByClient();
}
