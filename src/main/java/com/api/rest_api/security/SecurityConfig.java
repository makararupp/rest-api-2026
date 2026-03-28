package com.api.rest_api.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    //Define Security Filter Chin
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.csrf(csrf-> csrf.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }

    @Bean
    public InMemoryUserDetailsManager memoryUserDetailsManager(PasswordEncoder encoder){
        UserDetails user = User.builder()
                .username("user")
                .password(encoder.encode("12345678"))
                .roles("User")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(encoder.encode("78945611"))
                .roles("Admin", "Super Admin")
                .build();
        return new InMemoryUserDetailsManager(user, admin);
    }

}
