package com.veterinaria.unidosPorLosAnimales;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.veterinaria.unidosPorLosAnimales.model.Mascota;

public class MascotaTest {

    @Test
    public void testGettersYSettersManuales() {
        // 1. Preparación: Creamos una instancia del modelo
        Mascota mascota = new Mascota();
        
        // 2. Ejecución: Usamos métodos setter manuales
        mascota.setId(1L);
        mascota.setNombre("Luna");
        mascota.setEspecie("Perro");
        mascota.setRaza("Pastor Alemán");
        mascota.setEdad(3);
        mascota.setGenero("Hembra");
        mascota.setUbicacion("Madrid");
        mascota.setEstadoAdopcion("Disponible");
        mascota.setFotoUrl("http://example.com/luna.jpg");
        // Si tienes más atributos, agrégalos aquí. Ejemplo: mascota.setEspecie("Perro");

        // 3. Verificación: Comprobamos que los getters devuelvan lo correcto
        assertEquals(1L, mascota.getId(), "El ID debería ser 1");
        assertEquals("Luna", mascota.getNombre(), "El nombre debería ser Luna");
        assertEquals("Perro", mascota.getEspecie(), "La especie debería ser Perro");
        assertEquals("Pastor Alemán", mascota.getRaza(), "La raza debería ser Pastor Alemán");
        assertEquals(3, mascota.getEdad(), "La edad debería ser 3");
        assertEquals("Hembra", mascota.getGenero(), "El género debería ser Hembra");
        assertEquals("Madrid", mascota.getUbicacion(), "La ubicación debería ser Madrid");
        assertEquals("Disponible", mascota.getEstadoAdopcion(), "El estado de adopción debería ser Disponible");
        assertEquals("http://example.com/luna.jpg", mascota.getFotoUrl(), "La URL de la foto debería ser http://example.com/luna.jpg");
        
    }
}