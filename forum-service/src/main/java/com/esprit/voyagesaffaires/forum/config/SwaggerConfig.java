package com.esprit.voyagesaffaires.forum.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Forum Service API")
                        .version("1.0.0")
                        .description("API pour la gestion du forum de Voyages & Affaires")
                        .contact(new Contact()
                                .name("Voyages & Affaires Team")
                                .email("contact@voyagesaffaires.com")));
    }
}
