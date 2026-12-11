package de.htwberlin.kalorientracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Service: die "Logik"-Schicht zwischen Controller (HTTP) und Repository (Datenbank)
@Service
public class GerichtService {

    // @Autowired: Spring gibt uns das fertige Repository ("injecten")
    @Autowired
    private GerichtRepository repo;

    // Alle Gerichte aus der Datenbank holen (SELECT * FROM gericht)
    public Iterable<Gericht> getAll() {
        return repo.findAll();
    }

    // Ein neues Gericht speichern (INSERT INTO gericht ...). Zurück kommt es mit der neuen id.
    public Gericht save(Gericht gericht) {
        // Ein neues Gericht bekommt seine id immer von der Datenbank.
        // Schickt jemand eine id mit, wird sie ignoriert, sonst würde ein vorhandenes Gericht überschrieben.
        gericht.setId(null);
        return repo.save(gericht);
    }
}
