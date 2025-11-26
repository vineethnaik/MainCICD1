package com.agrizen.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // For development and testing: allow requests from the deployed GitHub Pages
        // origin and from local dev servers. Using allowedOriginPatterns allows
        // wildcard/origin pattern matching and works with allowCredentials.
        // In production, tighten this to specific trusted origins.
        registry.addMapping("/api/**")
                .allowedOriginPatterns("https://*.github.io", "http://localhost:3000", "http://127.0.0.1:3000", "http://localhost:3344", "http://127.0.0.1:3344")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
        
        // Also allow /uploads and /payment endpoints
        registry.addMapping("/uploads/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
        
        // Legacy payment endpoint (kept for backward compatibility)
        registry.addMapping("/payment")
                .allowedOriginPatterns("https://*.github.io", "http://localhost:3000", "http://127.0.0.1:3000", "http://localhost:3344", "http://127.0.0.1:3344")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
        
        // New payments endpoint under /api
        registry.addMapping("/api/payments")
                .allowedOriginPatterns("https://*.github.io", "http://localhost:3000", "http://127.0.0.1:3000", "http://localhost:3344", "http://127.0.0.1:3344")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
