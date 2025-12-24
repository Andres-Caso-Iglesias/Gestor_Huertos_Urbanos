package com.gestor.huertos;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
@EntityScan("com.gestor.huertos.model")
public class GestorHuertosApplication {

    private static final Logger logger = LoggerFactory.getLogger(GestorHuertosApplication.class);

    public static void main(String[] args) {
        try {
            logger.info("Iniciando GestorHuertosApplication...");
            SpringApplication application = new SpringApplication(GestorHuertosApplication.class);
            ApplicationContext context = application.run(args);
            logger.info("GestorHuertosApplication iniciada exitosamente. Contexto: {}", context.getId());
        } catch (Exception e) {
            logger.error("Error al iniciar GestorHuertosApplication: ", e);
            throw e;
        }
    }

    @EventListener
    public void onContextRefreshed(ContextRefreshedEvent event) {
        logger.info("Contexto de Spring refrescado: {}", event.getApplicationContext().getId());
    }

    @EventListener
    public void onContextClosed(ContextClosedEvent event) {
        logger.info("Contexto de Spring cerrado: {}", event.getApplicationContext().getId());
    }
}
