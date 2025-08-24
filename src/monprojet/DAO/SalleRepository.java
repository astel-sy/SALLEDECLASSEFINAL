package monprojet.DAO;


import monprojet.Entites.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface pour l'accès aux données de l'entité Salle.
 * Elle hérite de JpaRepository pour bénéficier des opérations CRUD standard.
 * Le premier type générique est l'entité (Salle), et le second est le type
 * de la clé primaire de l'entité (Long).
 */
@Repository

public interface SalleRepository extends JpaRepository<Salle, Long> {}
