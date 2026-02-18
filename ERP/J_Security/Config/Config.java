package com.example.ERP.J_Security.Config;

import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;@Configuration
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class Config {

    private final JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                        // ✅ ONLY LOGIN PUBLIC
                        .requestMatchers("/api/auth/login").permitAll()

                        // ADMIN only
                        .requestMatchers("/api/master/**").hasRole("ADMIN")
                        .requestMatchers("/api/reports/**").hasRole("ADMIN")

                        // ADMIN + WAREHOUSE
                        .requestMatchers("/api/sales-profit/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/sales/**").hasAnyRole("ADMIN", "WAREHOUSE","CUSTOMER")
                        .requestMatchers("/api/inventory/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/delivery/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/purchase/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/packing/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/logistics/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/deliveries/**").hasAnyRole("ADMIN", "WAREHOUSE")
                        .requestMatchers("/api/stock-transfer/**").hasAnyRole("ADMIN", "WAREHOUSE")

                        // ADMIN + SUPPORT
                        .requestMatchers("/api/customers/**").hasAnyRole("ADMIN", "SUPPORT")

                        .requestMatchers("/api/orders/**").authenticated()

                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .httpBasic(httpBasic -> httpBasic.disable());

        return http.build();
    }
}
