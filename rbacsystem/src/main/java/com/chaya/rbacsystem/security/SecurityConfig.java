package com.chaya.rbacsystem.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

                // AUTH APIs are open
                .requestMatchers("/api/auth/**").permitAll()

                // FILE APIs
                .requestMatchers("/api/files/upload").hasRole("DOCTOR")
                .requestMatchers("/api/files/share").hasRole("DOCTOR")
                .requestMatchers("/api/files/my").hasAnyRole("DOCTOR","NURSE","PATIENT","PHARMACIST")
                .requestMatchers("/api/files/download/**").hasAnyRole("DOCTOR","NURSE","PATIENT","PHARMACIST")

                // PRESCRIPTION APIs
                .requestMatchers(HttpMethod.POST, "/api/prescriptions").hasRole("DOCTOR")
                .requestMatchers(HttpMethod.GET, "/api/prescriptions/**")
                .hasAnyRole("DOCTOR","PATIENT","NURSE","PHARMACIST")

                // PATIENT APIs
                .requestMatchers("/api/patients/**").hasAnyRole("ADMIN","RECEPTIONIST","DOCTOR")

                // BILLING APIs
                .requestMatchers("/api/bills/**").hasRole("RECEPTIONIST")

                // Any other request needs authentication
                .anyRequest().authenticated()
            )
            // Stateless session
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // Add JWT filter
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}