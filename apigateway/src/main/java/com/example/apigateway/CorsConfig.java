package com.example.apigateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        
        // Allow origins
        corsConfig.addAllowedOrigin("http://localhost:4200");      // Angular dev server
        corsConfig.addAllowedOrigin("http://localhost:3000");      // Alternative dev port
        corsConfig.addAllowedOrigin("http://localhost");           // Production localhost
        corsConfig.addAllowedOrigin("http://127.0.0.1:4200");      // Alternative localhost
        
        // Allow HTTP methods
        corsConfig.addAllowedMethod("GET");
        corsConfig.addAllowedMethod("POST");
        corsConfig.addAllowedMethod("PUT");
        corsConfig.addAllowedMethod("DELETE");
        corsConfig.addAllowedMethod("PATCH");
        corsConfig.addAllowedMethod("OPTIONS");
        
        // Allow headers
        corsConfig.addAllowedHeader("*");
        
        // Allow credentials (cookies, authorization headers)
        corsConfig.setAllowCredentials(true);
        
        // Max age for preflight requests (in seconds)
        corsConfig.setMaxAge(3600L);
        
        // Expose headers if needed
        corsConfig.addExposedHeader("Authorization");
        corsConfig.addExposedHeader("Content-Type");
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);
        
        return new CorsWebFilter(source);
    }
}
