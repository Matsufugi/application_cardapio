package com.cardapio.main.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:5173") // FRONTEND
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*") // Permite todos os headers
                .allowCredentials(true) // Permite credenciais (cookies, headers de autenticação)
                .maxAge(3600); // Tempo de cache para pre-flight requests (em segundos)
    }
}
