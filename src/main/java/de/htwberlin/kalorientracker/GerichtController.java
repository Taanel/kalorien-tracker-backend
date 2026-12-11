package de.htwberlin.kalorientracker;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GerichtController {

    @Autowired
    private GerichtService service;

    // GET /gerichte: alle Gerichte aus der Datenbank als JSON-Liste
    @GetMapping("/gerichte")
    public ResponseEntity<Iterable<Gericht>> getGerichte() {
        return ResponseEntity.ok(service.getAll());
    }

    // POST /gerichte: neues Gericht speichern.
    // @RequestBody: Spring macht aus dem JSON im Request ein Gericht-Objekt.
    // @Valid: prüft die Regeln in Gericht (@NotBlank, @Size, @Positive).
    // Ist etwas falsch, antwortet Spring selbst mit 400 (Bad Request).
    // Antwort: 201 (Created) und das gespeicherte Gericht mit seiner neuen id.
    @PostMapping("/gerichte")
    public ResponseEntity<Gericht> createGericht(@Valid @RequestBody Gericht gericht) {
        Gericht gespeichert = service.save(gericht);
        return ResponseEntity.status(HttpStatus.CREATED).body(gespeichert);
    }
}
