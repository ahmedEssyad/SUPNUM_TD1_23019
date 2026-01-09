package com.supnum.servermanagement.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Server Management API")
                        .version("1.0.0")
                        .description("API REST pour la gestion et le monitoring des serveurs dans un data center. " +
                                    "Cette API permet de créer, lister, renommer, démarrer, arrêter et supprimer des serveurs. " +
                                    "Un serveur en cours d'exécution ne peut pas être supprimé.")
                        .contact(new Contact()
                                .name("SUPNUM TD1")
                                .email("contact@supnum.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
