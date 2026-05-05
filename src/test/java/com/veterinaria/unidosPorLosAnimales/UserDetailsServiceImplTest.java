package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.security.UserDetailsServiceImpl;

import com.veterinaria.unidosPorLosAnimales.model.Usuario;
import com.veterinaria.unidosPorLosAnimales.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;

@ExtendWith(MockitoExtension.class)
public class UserDetailsServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Test
    public void testCargarUsuarioExistente() {
        // 1. Preparación: Simulamos un usuario en la base de datos
        Usuario usuarioFicticio = new Usuario();
        usuarioFicticio.setUsername("carlos");
        usuarioFicticio.setPassword("clave_secreta");

        Mockito.when(usuarioRepository.findByUsername("carlos")).thenReturn(Optional.of(usuarioFicticio));

        // 2. Ejecución: Llamamos al servicio
        UserDetails userDetails = userDetailsService.loadUserByUsername("carlos");

        // 3. Verificación: Comprobamos que se transformó correctamente
        assertNotNull(userDetails, "El UserDetails no debe ser nulo");
        assertEquals("carlos", userDetails.getUsername(), "El nombre de usuario debe coincidir");
        assertEquals("clave_secreta", userDetails.getPassword(), "La contraseña debe coincidir");
    }

    @Test
    public void testCargarUsuarioNoExistente() {
        // 1. Preparación: Simulamos que la base de datos no encuentra nada (Optional vacío)
        Mockito.when(usuarioRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        // 2 y 3. Ejecución y Verificación: Comprobamos que lance la excepción exacta
        assertThrows(UsernameNotFoundException.class, () -> {
            userDetailsService.loadUserByUsername("usuario_fantasma");
        }, "Debería lanzar UsernameNotFoundException si el usuario no existe");
    }
}
