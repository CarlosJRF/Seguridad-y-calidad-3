package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import com.veterinaria.unidosPorLosAnimales.repository.UsuarioRepository;
import static org.junit.jupiter.api.Assertions.*;

// Esta anotación prepara una base de datos en memoria solo para esta prueba
@DataJpaTest 
public class UsuarioRepositoryTest {

    // Inyectamos el repositorio para probarlo
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void testGuardarYRecuperarUsuario() {
        // 1. Preparación: Preparamos un usuario con datos válidos
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername("administrador_prueba");
        nuevoUsuario.setPassword("clave1234");
        nuevoUsuario.setRol("ROLE_ADMIN");

        // 2. Ejecución: Le pedimos al repositorio que guarde el usuario en la BD
        Usuario usuarioGuardado = usuarioRepository.save(nuevoUsuario);

        // 3. Verificación:
        // Comprobamos que el usuario no sea nulo
        assertNotNull(usuarioGuardado, "El usuario guardado no debe ser nulo");
        // Comprobamos que la base de datos le haya generado un ID automáticamente
        assertNotNull(usuarioGuardado.getId(), "La base de datos debe asignar un ID automáticamente al guardar");
        // Comprobamos que los datos se mantengan intactos
        assertEquals("administrador_prueba", usuarioGuardado.getUsername(), "El username debe coincidir");
    }
}