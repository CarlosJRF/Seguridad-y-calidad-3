package com.veterinaria.unidosPorLosAnimales;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.veterinaria.unidosPorLosAnimales.model.Usuario;

public class UsuarioTest {

    @Test
    public void testGettersYSettersUsuario() {
        // 1. Preparación 
        Usuario usuario = new Usuario();
        
        // 2. Ejecución 
        usuario.setId(1L);
        usuario.setUsername("admin");
        usuario.setPassword("secreta123");
        usuario.setRol("ROLE_ADMIN");

        // 3. Verificación 
        assertEquals(1L, usuario.getId(), "El ID debe coincidir");
        assertEquals("admin", usuario.getUsername(), "El username debe coincidir");
        assertEquals("secreta123", usuario.getPassword(), "El password debe coincidir");
        assertEquals("ROLE_ADMIN", usuario.getRol(), "El rol debe coincidir");
    }
}
