package umg.edu.gt.facturas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Aplicación principal del Componente B - Sistema de Gestión de Facturas.
 * Cumple con principios SOLID y arquitectura limpia.
 */
@SpringBootApplication
@EnableFeignClients(basePackages = {"umg.edu.gt.logistica.client", "umg.edu.gt.facturas.client"})
public class ComponenteBApplication {

    public static void main(String[] args) {
        SpringApplication.run(ComponenteBApplication.class, args);
    }
}
