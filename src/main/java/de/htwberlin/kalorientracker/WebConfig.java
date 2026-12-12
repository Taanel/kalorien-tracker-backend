package de.htwberlin.kalorientracker;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedMethods("*")
                // Nur diese Frontends dürfen das Backend aus dem Browser aufrufen (CORS)
                .allowedOrigins(
                        // lokal mit "npm run dev"
                        "http://localhost:5173",
                        // Frontend auf Render (seit M4 in Thanhs Render-Konto)
                        "https://kalorien-tracker-frontend-z76n.onrender.com",
                        // altes Frontend aus M3 (Benjamins Render-Konto)
                        "https://kalorien-tracker-frontend.onrender.com"
                );
    }
}