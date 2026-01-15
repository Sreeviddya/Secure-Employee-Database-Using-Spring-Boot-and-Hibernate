package com.employeeaudit.secure_logs.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();

        // Create users with roles as per SecurityConstants using encoded passwords
        manager.createUser(User.withUsername(SecurityConstants.ADMIN_USERNAME)
                .password(passwordEncoder.encode(SecurityConstants.ADMIN_PASSWORD))
                .roles(SecurityConstants.ROLE_ADMIN)
                .build());

        manager.createUser(User.withUsername(SecurityConstants.MANAGER_USERNAME)
                .password(passwordEncoder.encode(SecurityConstants.MANAGER_PASSWORD))
                .roles(SecurityConstants.ROLE_MANAGER)
                .build());

        manager.createUser(User.withUsername(SecurityConstants.EDITOR_USERNAME)
                .password(passwordEncoder.encode(SecurityConstants.EDITOR_PASSWORD))
                .roles(SecurityConstants.ROLE_EDITOR)
                .build());

        manager.createUser(User.withUsername(SecurityConstants.READER_USERNAME)
                .password(passwordEncoder.encode(SecurityConstants.READER_PASSWORD))
                .roles(SecurityConstants.ROLE_READER)
                .build());

        return manager;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Require authentication for all requests; method-level @PreAuthorize annotations will enforce role checks.
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
