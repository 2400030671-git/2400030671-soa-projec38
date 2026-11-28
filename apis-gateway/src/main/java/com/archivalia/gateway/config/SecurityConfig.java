package com.archivalia.gateway.config;

import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;

import javax.crypto.SecretKey;

@Configuration
public class SecurityConfig {

    private static final String SECRET =
            "ArchivaliaLibrarySecretKeyForJWTAuthentication2026";

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth-service/**").permitAll()
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 ->
                oauth2.jwt(Customizer.withDefaults())
            );

        return http.build();
    }

    @Bean
    public JwtDecoder jwtDecoder() {

    	SecretKey key = new SecretKeySpec(
    	        SECRET.getBytes(StandardCharsets.UTF_8),
    	        "HmacSHA384"
    	);

    	return NimbusJwtDecoder.withSecretKey(key)
    	        .macAlgorithm(MacAlgorithm.HS384)
    	        .build();
    }
}