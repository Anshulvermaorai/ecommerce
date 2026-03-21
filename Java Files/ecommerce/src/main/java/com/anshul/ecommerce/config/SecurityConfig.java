package com.anshul.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for testing APIs
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/health", "/api/products/**").permitAll() // Let everyone see these
                        .anyRequest().authenticated() // Everything else needs a login
                )
                .formLogin(form -> form.disable()) // This removes that login screen!
                .httpBasic(basic -> {}); // Allows testing via Postman or browser headers

        return http.build();
    }
}