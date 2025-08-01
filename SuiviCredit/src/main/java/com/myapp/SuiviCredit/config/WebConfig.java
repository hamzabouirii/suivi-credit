package com.myapp.SuiviCredit.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // autorise toutes les routes
                .allowedOrigins("*")  // autorise ton frontend React
                .allowedMethods("GET", "POST", "PUT", "DELETE")  // autorise ces méthodes
                .allowedHeaders("*");  // autorise tous les headers
    }
}
