
package tn.esprit.autoloc.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Domain.Reservation;
import tn.esprit.autoloc.Dto.ReservationResponseDto;
import tn.esprit.autoloc.repository.IReservationRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservation {

    private final IReservationRepository reservationRepository;
    private final IReservationMapper reservationMapper;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    // Consulter toutes les réservations avec DTO
    @Override
    public List<ReservationResponseDto> getAllReservations() {

        List<Reservation> reservations = reservationRepository.findAll();

        return reservationMapper.toResponseDtoList(reservations);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    // Consulter les réservations d'un client
    @Override
    public List<ReservationResponseDto> getReservationsByClient(Long idClient) {

        List<Reservation> reservations =
                reservationRepository.getReservationsByClient(idClient); // requete JPQL

        return reservationMapper.toResponseDtoList(reservations);
    }

    // ===== Atelier JPQL =====
    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }
}
