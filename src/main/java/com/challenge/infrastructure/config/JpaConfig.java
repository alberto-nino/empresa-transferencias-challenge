package com.challenge.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración de JPA
 */
@Configuration
@EnableJpaRepositories(basePackages = "com.challenge.infrastructure.persistence.repository")
@EnableTransactionManagement
public class JpaConfig {
}