package com.example.securetask.config;

import com.example.securetask.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.*;
import org.springframework.security.config.annotation.authentication.configuration.*;
import org.springframework.security.config.annotation.method.configuration.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity          // enables @PreAuthorize on controllers
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserService userService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // ── URL access rules ──────────────────────────────────
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/admin/**", "/audit-log").hasRole("ADMIN")
                        .requestMatchers("/register", "/login", "/css/**", "/js/**",
                                "/error", "/h2-console/**").permitAll()
                        .anyRequest().authenticated()
                )
                // ── Login ─────────────────────────────────────────────
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/tasks", true)
                        .failureUrl("/login?error")
                        .permitAll()
                )
                // ── Logout ────────────────────────────────────────────
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                )
                // ── CSRF: enabled by default, no change needed ─────────
                // ── Session ───────────────────────────────────────────
                .sessionManagement(sess -> sess
                        .maximumSessions(1)  // prevent session fixation
                )
                // ── Security headers ──────────────────────────────────
                .headers(headers -> headers
                        .contentSecurityPolicy(csp -> csp.policyDirectives("default-src 'self'; script-src 'self'; style-src 'self' 'unsafe-inline'"))
                        .frameOptions(f -> f.sameOrigin())
                );
        return http.build();
    }


    @Bean
    public AuthenticationManager authManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}

