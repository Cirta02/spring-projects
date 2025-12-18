package com.ecoalis.service;

import com.ecoalis.config.AppConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MonServiceTest {

    @Test
    void testMonService() {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {
            MonService service = ctx.getBean(MonService.class);
            assertNotNull(service);  // Vérifie que le bean a bien été instancié
            service.doSomething();   // L’aspect LoggerAspect doit logger l’appel
        }
    }
}
