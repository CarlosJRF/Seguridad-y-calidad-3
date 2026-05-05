package com.veterinaria.unidosPorLosAnimales;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.veterinaria.unidosPorLosAnimales.dto.AuthResponse;

public class AuthResponseTest {

    @Test
    public void testGettersYSettersAuthResponse() {
        // 1. Preparación: Creamos la instancia de la respuesta
        AuthResponse response = new AuthResponse("un-token-jwt-muy-largo-y-seguro");
        
        // 2. Ejecución: Asignamos un token simulado usando el método setToken
        response.setToken("un-token-jwt-muy-largo-y-seguro");

        // 3. Verificación: Comprobamos que el dato se guardó y se puede recuperar
        assertEquals("un-token-jwt-muy-largo-y-seguro", response.getToken(), "El token guardado debe coincidir con el asignado");
    }
}