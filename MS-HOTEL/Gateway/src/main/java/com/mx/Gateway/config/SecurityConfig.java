package com.mx.Gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

            	    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

            	    // Login público
            	    .requestMatchers(
            	            "/login/**",
            	            "/login/registro")
            	    .permitAll()

            	    // Consultas
            	    .requestMatchers(HttpMethod.GET,
            	            "/huespedes/**",
            	            "/habitaciones/**",
            	            "/reservaciones/**")
            	    .hasAnyRole("USER","ADMIN")

            	    // Altas, bajas, modificaciones
            	    .requestMatchers(
            	            "/huespedes/**",
            	            "/habitaciones/**",
            	            "/reservaciones/**")
            	    .hasRole("ADMIN")

            	    .anyRequest().authenticated()
            	)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

