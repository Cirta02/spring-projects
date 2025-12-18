package com.ecoalis.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(jsr250Enabled = true) // pour @RolesAllowed
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        // Création des utilisateurs en mémoire
        UserDetails userDany = User.withUsername("dany")
                .password("456")
                .roles("DIRECTION", "USER")
                .build();

        UserDetails userFelix = User.withUsername("felix")
                .password("123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(userDany, userFelix);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Pour TP uniquement, mot de passe en clair
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().hasRole("USER") // toutes les vues nécessitent ROLE_USER
                )
                .formLogin(form -> form
                        .loginPage("/login") // page de login personnalisée (facultatif)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout") // URL de déconnexion
                        .permitAll()
                );

        return http.build();
    }
}
