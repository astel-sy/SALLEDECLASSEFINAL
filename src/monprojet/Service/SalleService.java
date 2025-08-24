package monprojet.Service;

import monprojet.DAO.SalleRepository;
import monprojet.Entites.Salle;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalleService {

    @Autowired
    private SalleRepository salleRepository;

    public List<Salle> trouverTout() {
        return salleRepository.findAll();
    }

    public Optional<Salle> trouverParId(Long id) {
        return salleRepository.findById(id);
    }

    public Salle sauvegarder(Salle salle) {
        return salleRepository.save(salle);
    }

    public void supprimerParId(Long id) {
        salleRepository.deleteById(id);
    }
}