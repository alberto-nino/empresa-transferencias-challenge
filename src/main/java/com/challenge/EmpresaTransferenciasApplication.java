package com.challenge;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot
 */
@SpringBootApplication
@OpenAPIDefinition
public class EmpresaTransferenciasApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpresaTransferenciasApplication.class, args);
    }
}