package de.htwberlin.kalorientracker;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// @Entity: Diese Klasse wird eine Tabelle in der Datenbank (eine Zeile = ein Gericht)
@Entity
// Lombok: erzeugt alle Getter und Setter automatisch (Jackson braucht sie für JSON)
@Getter
@Setter
// Lombok: leerer Konstruktor, den Hibernate braucht, um Objekte aus der Datenbank zu bauen
@NoArgsConstructor
public class Gericht {

    // @Id: Primärschlüssel. Die Datenbank vergibt die Nummer selbst (1, 2, 3, ...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Validation: Der Name darf nicht leer und nicht länger als 100 Zeichen sein
    @NotBlank(message = "Name darf nicht leer sein")
    @Size(max = 100, message = "Name darf höchstens 100 Zeichen haben")
    private String name;

    // Validation: Kalorien müssen größer als 0 sein
    @Positive(message = "Kalorien müssen größer als 0 sein")
    private int kcal;

    public Gericht(String name, int kcal) {
        this.name = name;
        this.kcal = kcal;
    }
}
