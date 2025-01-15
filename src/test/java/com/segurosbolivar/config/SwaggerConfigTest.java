package com.segurosbolivar.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import springfox.documentation.spring.web.plugins.Docket;

import static org.junit.jupiter.api.Assertions.*;

class SwaggerConfigTest {
    @Test
    void testProductApiBean() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SwaggerConfig.class);

        Docket docket = context.getBean(Docket.class);
        assertNotNull(docket, "El bean 'productApi' debería estar registrado en el contexto.");

        assertEquals("2.0", docket.getDocumentationType().getVersion(),
                "El tipo de documentación debería ser Swagger 2.0.");

        context.close();
    }
}