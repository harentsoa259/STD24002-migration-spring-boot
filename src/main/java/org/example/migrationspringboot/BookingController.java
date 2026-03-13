package org.example.migrationspringboot;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private List<Booking> maListe = new ArrayList<>();

    @GetMapping
    public List<Booking> afficherTout() {
        return maListe;
    }


    @PostMapping
    public ResponseEntity<?> ajouter(@Valid @RequestBody Booking nouvelleResa) {

        for (Booking b : maListe) {
            if (b.getRoomNumber() == nouvelleResa.getRoomNumber() &&
                    b.getBookingDate().equals(nouvelleResa.getBookingDate())) {

                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Désolé, cette chambre est déjà occupée ce jour-là.");
            }
        }

        maListe.add(nouvelleResa);

        return ResponseEntity.ok(maListe);
    }
}