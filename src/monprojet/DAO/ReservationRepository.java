package monprojet.DAO;


import monprojet.Entites.Salle;
import monprojet.Entites.Réservation;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import  org.springframework.data.repository.ListCrudRepository;


@Repository

public interface ReservationRepository extends JpaRepository<Réservation, Long> {

    List<Réservation> findBySalleIdAndDateReservationAndHeureDebutLessThanEqualAndHeureFinGreaterThanEqual(
            Long salleId, LocalDate dateReservation, LocalTime nouvelleHeureFin, LocalTime nouvelleHeureDebut);
}
