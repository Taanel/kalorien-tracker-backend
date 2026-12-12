# Kalorien-Tracker – Backend

Webanwendung zum Erfassen von Gerichten und Kalorien. Später können Nutzer:innen eintragen, was sie gegessen haben, ihr Tagesziel im Blick behalten und bekommen Gerichte vorgeschlagen, die noch in ihr Kalorienbudget passen.

Dieses Repository enthält das **Backend** (Spring Boot).

Projekt im Modul **Webtechnologien**, HTW Berlin, WiSe 2026/27.

## Team 04

- Thanh Lindemann
- Benjamin Voigt

Übung: 2. Zug, 2. Gruppe (Mo 13:45)

## Live auf Render

- Backend-API: https://kalorien-tracker-backend-45tu.onrender.com/gerichte
- Frontend: https://kalorien-tracker-frontend-z76n.onrender.com
- Zugehöriges Frontend-Repository: https://github.com/Taanel/kalorien-tracker-frontend

Hinweis: Render (kostenlos) schläft nach einer Pause ein, der erste Aufruf kann bis zu 1 Minute dauern.

## Stand Milestone 1

- Entity `Gericht` mit den Attributen `name` und `kcal`
- GET-Route `/gerichte`, die eine Liste von Beispiel-Gerichten als JSON zurückgibt (seit Milestone 4 kommen die Gerichte aus der Datenbank, siehe unten)

## Stand Milestone 4

- Gerichte werden in einer PostgreSQL-Datenbank auf Render gespeichert (Spring Data JPA)
- Aufbau: `GerichtController` (REST) → `GerichtService` → `GerichtRepository` (Datenbank)
- `GET /gerichte` gibt alle gespeicherten Gerichte zurück
- `POST /gerichte` speichert ein neues Gericht, z. B. `{"name": "Phở Bò", "kcal": 450}`
  - Antwort `201 Created` mit dem gespeicherten Gericht und seiner `id`
  - Antwort `400 Bad Request`, wenn der Name leer oder länger als 100 Zeichen ist oder die Kalorien nicht größer als 0 sind (Validation)

## Starten

Das Backend braucht drei Umgebungsvariablen für die Datenbank (nie ins Repository schreiben!):

| Variable | Beispiel |
|---|---|
| `DB_URL` | `jdbc:postgresql://<hostname>:5432/<datenbankname>` |
| `DB_USER` | Benutzername der Datenbank |
| `DB_PASSWORD` | Passwort der Datenbank |

Auf Render stehen sie beim Web Service unter „Environment“, lokal z. B. in der IntelliJ-Run-Configuration.

```bash
./gradlew bootRun
```

Danach im Browser: `http://localhost:8080/gerichte`

Tests (laufen mit einer H2-Datenbank im Arbeitsspeicher, brauchen keine Umgebungsvariablen):

```bash
./gradlew test
```

## Tech-Stack

Java 25 · Spring Boot 4.1 · Gradle · Spring Data JPA · PostgreSQL (Render) · Lombok · Bean Validation
