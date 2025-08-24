package monprojet.Presentation;

import monprojet.DTO.DemandeReservation;
import monprojet.Entites.Réservation;
import monprojet.Service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationControleur {

    @Autowired
    private ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Réservation> creerReservation(@RequestBody DemandeReservation demande) {
        try {
            Réservation nouvelleReservation = reservationService.creerReservation(
                    demande.getSalleId(),
                    demande.getEmailUtilisateur(),
                    demande.getDateReservation(),
                    demande.getHeureDebut(),
                    demande.getHeureFin()
            );
            return new ResponseEntity<>(nouvelleReservation, HttpStatus.CREATED);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<Réservation>> obtenirToutesLesReservations() {
        List<Réservation> reservations = reservationService.trouverTout();
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }
}
