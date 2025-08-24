package monprojet.Service;


import monprojet.DAO.ReservationRepository;
import monprojet.DAO.SalleRepository;
import monprojet.Entites.Réservation;
import monprojet.Entites.Salle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private SalleRepository salleRepository;

    @Transactional
    public Réservation creerReservation(Long salleId, String emailUtilisateur, LocalDate dateReservation, LocalTime heureDebut, LocalTime heureFin) {

        // CORRECTION : Appel de findById() sur l'instance 'salleRepository'
        Salle salle = salleRepository.findById(salleId)
                .orElseThrow(() -> new IllegalArgumentException("Salle avec l'ID " + salleId + " non trouvée."));

        // CORRECTION : Appel de findBySalleIdAnd... sur l'instance 'reservationRepository'
        List<Réservation> reservationsEnConflit = reservationRepository.findBySalleIdAndDateReservationAndHeureDebutLessThanEqualAndHeureFinGreaterThanEqual(
                salleId, dateReservation, heureFin, heureDebut);

        if (!reservationsEnConflit.isEmpty()) {
            throw new IllegalStateException("La salle est déjà réservée pour ce créneau horaire.");
        }

        Réservation nouvelleReservation = new Réservation();
        nouvelleReservation.setSalle(salle);
        nouvelleReservation.setEmailUtilisateur(emailUtilisateur);
        nouvelleReservation.setDateReservation(dateReservation);
        nouvelleReservation.setHeureDebut(heureDebut);
        nouvelleReservation.setHeureFin(heureFin);

        // CORRECTION : Appel de save() sur l'instance 'reservationRepository'
        return reservationRepository.save(nouvelleReservation);
    }

    public List<Réservation> trouverTout() {
        // CORRECTION : Appel de findAll() sur l'instance 'reservationRepository'
        return reservationRepository.findAll();
    }
}
