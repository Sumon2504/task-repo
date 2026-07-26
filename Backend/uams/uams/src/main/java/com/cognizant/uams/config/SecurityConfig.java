package com.cognizant.uams.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                        // 1. PUBLIC WEB FILES: Allow everyone to load HTML pages in their browser!
                        .requestMatchers("/", "/*.html", "/css/**", "/js/**").permitAll()

                        // 2. PUBLIC API ENDPOINTS: Login and Student Self-Registration
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/students/register").permitAll()

                        // 3. REGISTRAR: Manages the course catalog and transcripts
                        .requestMatchers(HttpMethod.POST, "/api/courses/add").hasRole("REGISTRAR")

                        // 4. FACULTY: Manages academics and grading
                        .requestMatchers("/api/grades/**").hasRole("FACULTY")

                        // 5. STUDENT: Manages their own enrollments
                        .requestMatchers("/api/enrollments/**").hasRole("STUDENT")

                        // 6. MIXED ACCESS: Viewing courses and transcripts
                        .requestMatchers(HttpMethod.GET, "/api/courses/**").hasAnyRole("REGISTRAR", "STUDENT", "ADMIN")
                        .requestMatchers("/api/transcripts/**").hasAnyRole("REGISTRAR", "STUDENT", "ADMIN")

                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}