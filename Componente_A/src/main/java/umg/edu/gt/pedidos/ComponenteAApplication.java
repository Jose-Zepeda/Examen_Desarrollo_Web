package umg.edu.gt.pedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Aplicación principal del Componente A - Sistema de Gestión de Pedidos.
 * Cumple con principios SOLID y arquitectura limpia.
 */
@SpringBootApplication
@EnableFeignClients(basePackages = {"umg.edu.gt.logistica.client", "umg.edu.gt.pedidos.client"})
public class ComponenteAApplication {

    public static void main(String[] args) {
        SpringApplication.run(ComponenteAApplication.class, args);
    }
}
