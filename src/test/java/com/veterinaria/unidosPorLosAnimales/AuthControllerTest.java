package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.controller.AuthController;
import org.springframework.security.authentication.AuthenticationManager;

import com.veterinaria.unidosPorLosAnimales.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.http.MediaType;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Simulamos las dependencias exactas que tienes en tu AuthController
    @MockitoBean
    private AuthenticationManager authenticationManager;

    @MockitoBean
    private JwtUtil jwtUtil;

    @Test
    public void testAuthenticateUser() throws Exception {
        // 1. Preparación: Creamos un JSON simulado para el LoginRequest
        String loginJson = "{\"username\":\"admin\", \"password\":\"1234\"}";

        // Simulamos la autenticación exitosa
        Authentication authentication = Mockito.mock(Authentication.class);
        Mockito.when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
               .thenReturn(authentication);

        // Simulamos la generación del token
        Mockito.when(jwtUtil.generateToken("admin")).thenReturn("token-simulado-exitoso");

        // 2 y 3. Ejecución y Verificación
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.token").value("token-simulado-exitoso"));
    }
}