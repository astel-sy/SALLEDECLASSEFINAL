package monprojet.Presentation;

import monprojet.Entites.Salle;
import monprojet.Service.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/salles")
public class SalleControleur {

    @Autowired
    private SalleService salleService;

    @GetMapping
    public ResponseEntity<List<Salle>> obtenirToutesLesSalles() {
        List<Salle> salles = salleService.trouverTout();
        return new ResponseEntity<>(salles, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Salle> obtenirSalleParId(@PathVariable Long id) {
        Optional<Salle> salle = salleService.trouverParId(id);
        return salle.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Salle> creerSalle(@RequestBody Salle salle) {
        Salle nouvelleSalle = salleService.sauvegarder(salle);
        return new ResponseEntity<>(nouvelleSalle, HttpStatus.CREATED);
    }
}
