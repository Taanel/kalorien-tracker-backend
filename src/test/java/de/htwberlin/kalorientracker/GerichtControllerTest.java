package de.htwberlin.kalorientracker;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// Startet die ganze App (mit H2-Testdatenbank) und schickt "unechte" HTTP-Anfragen an den Controller
@SpringBootTest
@AutoConfigureMockMvc
class GerichtControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void postSpeichertGerichtUndGetZeigtEs() throws Exception {
        // POST: neues Gericht schicken -> 201 und eine id zurück
        mockMvc.perform(post("/gerichte")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Pho Bo\", \"kcal\": 450}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Pho Bo"));

        // GET: das Gericht steht jetzt in der Liste
        mockMvc.perform(get("/gerichte"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.name == 'Pho Bo')].kcal").value(450));
    }

    @Test
    void postOhneNameGibt400() throws Exception {
        // Validation: leerer Name ist nicht erlaubt -> 400 Bad Request
        mockMvc.perform(post("/gerichte")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"\", \"kcal\": 450}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postMitZuLangemNamenGibt400() throws Exception {
        // Validation: mehr als 100 Zeichen sind nicht erlaubt -> 400 statt Datenbank-Fehler 500
        String langerName = "a".repeat(101);
        mockMvc.perform(post("/gerichte")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"" + langerName + "\", \"kcal\": 450}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postMitIdUeberschreibtNichts() throws Exception {
        // Erstes Gericht speichern und seine id aus der Antwort lesen
        String antwort = mockMvc.perform(post("/gerichte")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Original\", \"kcal\": 100}"))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        Integer originalId = JsonPath.read(antwort, "$.id");

        // Zweites Gericht mit genau dieser id: muss trotzdem NEU angelegt werden (andere id)
        mockMvc.perform(post("/gerichte")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\": " + originalId + ", \"name\": \"Angriff\", \"kcal\": 5}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(not(originalId)));

        // Das erste Gericht ist noch da und unverändert
        mockMvc.perform(get("/gerichte"))
                .andExpect(jsonPath("$[?(@.id == " + originalId + ")].name").value("Original"));
    }
}
