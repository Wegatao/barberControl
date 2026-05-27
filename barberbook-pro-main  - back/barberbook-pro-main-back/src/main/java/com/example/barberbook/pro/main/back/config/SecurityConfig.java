package com.example.barberbook.pro.main.back.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desativa proteção CSRF para facilitar o teste via API
            .authorizeHttpRequests(auth -> auth
                // Rotas públicas (ex: login, cadastro)
                .requestMatchers("/api/usuarios/**").permitAll()
                // Apenas ADMIN acessa as rotas de admin
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                // Todo o resto precisa estar autenticado
                .anyRequest().authenticated()
            );
            
        return http.build();
    }
}