package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.security.JwtUtil;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {

    // 1. Preparación: Instanciamos tu clase directamente
    private final JwtUtil jwtUtil = new JwtUtil();

    @Test
    public void testGenerarYExtraerToken() {
        String username = "usuario_prueba";

        // 2. Ejecución: Generamos el token
        String token = jwtUtil.generateToken(username);

        // 3. Verificación: Comprobamos que el token exista y contenga el usuario correcto
        assertNotNull(token, "El token generado no debe ser nulo");
        
        String extractedUsername = jwtUtil.extractUsername(token);
        assertEquals(username, extractedUsername, "El nombre de usuario extraído debe coincidir con el original");
    }

    @Test
    public void testValidarToken() {
        String username = "usuario_valido";
        String token = jwtUtil.generateToken(username);

        // Creamos un usuario simulado de Spring Security para la validación
        UserDetails userDetails = new User(username, "password", new ArrayList<>());

        // Verificamos que el token sea reconocido como válido para este usuario
        Boolean isValid = jwtUtil.validateToken(token, userDetails);
        assertTrue(isValid, "El token debería ser válido para el usuario correcto");
    }
}