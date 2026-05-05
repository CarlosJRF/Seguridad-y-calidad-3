package com.veterinaria.unidosPorLosAnimales;

import com.veterinaria.unidosPorLosAnimales.controller.WebController;
import com.veterinaria.unidosPorLosAnimales.security.JwtUtil;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WebController.class)
@AutoConfigureMockMvc(addFilters = false)
public class WebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtUtil jwtUtil;

    @Test
    public void testIndexRoute() throws Exception {
        // Simulamos un GET a la raíz y verificamos que devuelva la vista "index"
        mockMvc.perform(get("/"))
               .andExpect(status().isOk())
               .andExpect(view().name("index"));
    }

    @Test
    public void testLoginRoute() throws Exception {
        // Simulamos un GET a /login y verificamos que devuelva la vista "login"
        mockMvc.perform(get("/login"))
               .andExpect(status().isOk())
               .andExpect(view().name("login"));
    }

    @Test
    public void testAdminRoute() throws Exception {
        // Simulamos un GET a /admin y verificamos que devuelva la vista "admin"
        mockMvc.perform(get("/admin"))
               .andExpect(status().isOk())
               .andExpect(view().name("admin"));
    }
}