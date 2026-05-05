package com.veterinaria.unidosPorLosAnimales;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.veterinaria.unidosPorLosAnimales.repository.MascotaRepository;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class MascotaRepositoryTest {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Test
    public void testInyeccionRepositorio() {
        // Solo verificamos que el contexto de Spring cargue el repositorio correctamente
        assertNotNull(mascotaRepository, "El repositorio no debe ser nulo");
    }
}
