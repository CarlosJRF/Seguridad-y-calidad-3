package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.controller.MascotaController;
import com.veterinaria.unidosPorLosAnimales.model.Mascota;
import com.veterinaria.unidosPorLosAnimales.repository.MascotaRepository;
import com.veterinaria.unidosPorLosAnimales.security.JwtUtil;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MascotaController.class)
@AutoConfigureMockMvc(addFilters = false) // Desactiva seguridad JWT temporalmente para esta prueba
public class MascotaControllerTest {

    @Autowired
    private MockMvc mockMvc; // Permite simular llamadas web

    @MockitoBean
    private MascotaRepository mascotaRepository; // Simula la base de datos

    @MockitoBean
    private JwtUtil jwtUtil;

    @Test
    public void testObtenerMascotasPublicas() throws Exception {
        // 1. Preparación: Creamos un par de mascotas con algunos atributos de prueba
        Mascota mascota1 = new Mascota();
        mascota1.setId(1L);
        mascota1.setNombre("Max");
        mascota1.setEspecie("Perro");

        Mascota mascota2 = new Mascota();
        mascota2.setId(2L);
        mascota2.setNombre("Luna");
        mascota2.setEspecie("Gato");

        List<Mascota> listaSimulada = Arrays.asList(mascota1, mascota2);

        // Instruimos al mock: cuando el controlador llame a findAll(), entrega 'listaSimulada'
        Mockito.when(mascotaRepository.findAll()).thenReturn(listaSimulada);

        // Ejecución y Verificación
        // Hacemos un GET a la ruta exacta configurada en el controlador: /api/public/mascotas
        mockMvc.perform(get("/api/public/mascotas")
                .contentType(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk()) // Verifica que responda 200 OK
               .andExpect(jsonPath("$.size()").value(2)) // Verifica que devuelva 2 mascotas
               .andExpect(jsonPath("$[0].nombre").value("Max")) // Verifica el nombre de la primera
               .andExpect(jsonPath("$[1].especie").value("Gato")); // Verifica la especie de la segunda
    }
}
