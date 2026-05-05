package com.veterinaria.unidosPorLosAnimales.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desactivamos CSRF porque usaremos JWT
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/login", "/css/**", "/js/**").permitAll() // Páginas y recursos web públicos
                .requestMatchers("/api/auth/**").permitAll() // Rutas de API Login (Públicas)
                .requestMatchers("/api/public/**").permitAll() // API Catálogo y búsqueda (Públicas)
                .anyRequest().authenticated() // TODO lo demás es Privado y requiere token
            )

            .headers(headers -> headers
                .contentSecurityPolicy(csp -> csp
                    // default-src soluciona el "No Fallback"
                    // Quitamos el https: general para solucionar el "Wildcard" y ponemos la URL exacta de las fotos
                    .policyDirectives("default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline'; img-src 'self' data: https://via.placeholder.com; frame-ancestors 'none';")
                )
                // Esto previene ataques de Clickjacking (otra vulnerabilidad común del OWASP)
                .frameOptions(frameOptions -> frameOptions.sameOrigin())
            )


            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // No guardamos sesiones, dependemos del token

        // Ponemos filtro JWT
        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Herramienta para encriptar contraseñas de forma segura
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}