package com.veterinaria.unidosPorLosAnimales;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.veterinaria.unidosPorLosAnimales.dto.LoginRequest;

public class LoginRequestTest {

    @Test
    public void testGettersYSettersLoginRequest() {
        // 1. Preparación 
        LoginRequest request = new LoginRequest();
        
        // 2. Ejecución 
        request.setUsername("cliente1");
        request.setPassword("claveSegura");

        // 3. Verificación 
        assertEquals("cliente1", request.getUsername(), "El username del request debe coincidir");
        assertEquals("claveSegura", request.getPassword(), "El password del request debe coincidir");
    }
}