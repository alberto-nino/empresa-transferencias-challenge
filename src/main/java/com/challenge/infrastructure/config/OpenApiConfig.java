package com.challenge.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI/Swagger para documentación de la API
 */
@Configuration
public class OpenApiConfig {

    @Value("${server.servlet.context-path:/api/v1}")
    private String contextPath;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080" + contextPath)
                                .description("Servidor de desarrollo"),
                        new Server()
                                .url("https://api.ejemplo.com" + contextPath)
                                .description("Servidor de producción")
                ))
                .info(new Info()
                        .title("Sistema de Empresas y Transferencias API")
                        .description("API REST para gestión de empresas y sus transferencias bancarias. " +
                                "Funcionalidades principales: Adhesión de empresas al sistema, " +
                                "Registro de transferencias bancarias, Consulta de empresas adheridas en el ultimo mes, " +
                                "Consulta de empresas con transferencias en el ultimo mes.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Challenge Developer")
                                .email("developer@challenge.com")
                                .url("https://github.com/challenge/empresa-transferencias"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT"))
                );
    }
}