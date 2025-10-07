package com.company;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CLASE PRINCIPAL - Punto de entrada de la aplicación Spring Boot
 *
 * @SpringBootApplication incluye:
 * - @Configuration: Define esta clase como fuente de configuración de beans
 * - @EnableAutoConfiguration: Habilita la configuración automática de Spring Boot
 * - @ComponentScan: Escanea el paquete y subpaquetes buscando componentes
 */
@SpringBootApplication
public class UserManagementApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserManagementApiApplication.class, args);
    }
}