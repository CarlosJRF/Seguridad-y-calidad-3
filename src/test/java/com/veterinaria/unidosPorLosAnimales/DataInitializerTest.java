package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.model.Usuario;
import com.veterinaria.unidosPorLosAnimales.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

// Importaciones estáticas para que el código sea más limpio
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class) // Habilita el uso de Mocks de Mockito
public class DataInitializerTest {

    // 1. Simulamos las dependencias que usa DataInitializer
    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    // 2. Inyectamos los simulacros en la clase que vamos a probar
    @InjectMocks
    private DataInitializer dataInitializer;

    @Test
    public void testEjecucionConBaseDeDatosVacia() throws Exception {
        // Preparación (Arrange): Simulamos que count() devuelve 0
        Mockito.when(usuarioRepository.count()).thenReturn(0L);
        // Simulamos que el encriptador siempre devuelve una cadena
        Mockito.when(passwordEncoder.encode(anyString())).thenReturn("clave_encriptada");

        // Ejecución (Act): Llamamos al método run
        dataInitializer.run("args");

        // Verificación: Comprobamos que el método save() se haya llamado exactamente 3 veces
        verify(usuarioRepository, times(3)).save(any(Usuario.class));
    }

    @Test
    public void testEjecucionConBaseDeDatosLlena() throws Exception {
        // Preparación: Simulamos que ya hay 5 usuarios en la BD
        Mockito.when(usuarioRepository.count()).thenReturn(5L);

        // Ejecución: Llamamos al método run
        dataInitializer.run("args");

        // Verificación: Comprobamos que el método save() NO se haya llamado (0 veces)
        verify(usuarioRepository, times(0)).save(any(Usuario.class));
    }
}