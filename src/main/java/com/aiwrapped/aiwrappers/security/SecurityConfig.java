package com.aiwrapped.aiwrappers.security;

import java.util.Collections;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    KeycloakRoleConverter keycloakRoleConverter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(new CorsConfigurationSource() {
                @Override
                public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                    CorsConfiguration config = new CorsConfiguration();
                    config.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
                    config.setAllowedMethods(Collections.singletonList("*"));
                    config.setAllowedHeaders(Collections.singletonList("*"));
                    config.setExposedHeaders(Collections.singletonList("Authorization"));
                    return config;
                }
            }))
            .authorizeHttpRequests(requests -> requests
                .requestMatchers("/api/all/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/getbyid/**").hasAnyAuthority("admin", "user")
                .requestMatchers(HttpMethod.PUT, "/api/updateprod/**").hasAuthority("admin")
                .requestMatchers(HttpMethod.DELETE, "/api/delprod/**").hasAuthority("admin")
                .requestMatchers("/api/image/**", "/api/cat/**", "/error").permitAll()
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(ors -> ors.jwt(jwt ->
                jwt.jwtAuthenticationConverter(keycloakRoleConverter)));

        return http.build();
    }
}
