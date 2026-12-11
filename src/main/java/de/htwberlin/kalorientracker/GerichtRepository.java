package de.htwberlin.kalorientracker;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

// Nur ein Interface, ohne eigenen Code: Spring baut die Klasse dazu selbst.
// CrudRepository<Gericht, Long> = Entity Gericht, ID vom Typ Long.
// Fertige Methoden u. a.: save(...), findAll(), findById(...), deleteById(...)
@Repository
public interface GerichtRepository extends CrudRepository<Gericht, Long> {
}
