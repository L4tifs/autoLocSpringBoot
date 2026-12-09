package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Domain.Reservation;
import tn.esprit.autoloc.Dto.ReservationResponseDto;
import tn.esprit.autoloc.Services.IReservation;

import java.util.List;
@Tag(name="reservation")
@RestController
@RequestMapping("/api/reservations")
@AllArgsConstructor
public class ReservationController {

    private final IReservation reservationService;
    @Operation(description = "ajouter Reservation")

    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }

    @GetMapping
    public List<ReservationResponseDto> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(
            @PathVariable Long idClient) {

        return reservationService.getReservationsByClient(idClient);
    }

    // ===== Atelier JPQL =====
    @Operation(description = "Compter le nombre de reservations de chaque client")
    @GetMapping("/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

}