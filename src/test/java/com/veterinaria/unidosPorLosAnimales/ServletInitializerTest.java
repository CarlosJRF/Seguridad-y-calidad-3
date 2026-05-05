package com.veterinaria.unidosPorLosAnimales;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.builder.SpringApplicationBuilder;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ServletInitializerTest {

    @Test
    public void testConfigure() {
        // 1. Preparación
        ServletInitializer servletInitializer = new ServletInitializer();
        // Simulamos la herramienta de construcción de Spring Boot
        SpringApplicationBuilder builderMock = Mockito.mock(SpringApplicationBuilder.class);
        
        // Le decimos al mock que cuando se llame al método sources(), devuelva el mismo builder
        Mockito.when(builderMock.sources(UnidosPorLosAnimalesApplication.class)).thenReturn(builderMock);

        // 2. Ejecución
        // Llamamos al método configure. Al estar en el mismo paquete, tenemos acceso a él.
        SpringApplicationBuilder resultado = servletInitializer.configure(builderMock);

        // 3. Verificación
        assertNotNull(resultado, "El resultado del constructor no debería ser nulo");
        
        // Verificamos internamente que se haya vinculado la clase principal de tu aplicación
        Mockito.verify(builderMock).sources(UnidosPorLosAnimalesApplication.class);
    }
}