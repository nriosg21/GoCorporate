package com.gocorporate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.authorizeHttpRequests(auth -> auth

                // Rutas públicas mientras construimos las vistas
                .requestMatchers(
                        "/",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/webjars/**",
                        "/modulos/**",
                        "/error"
                ).permitAll()

                // Rutas protegidas para después
                .requestMatchers("/administrador/**")
                .hasRole("ADMINISTRADOR")

                .requestMatchers("/gerente/**")
                .hasAnyRole(
                        "GERENTE",
                        "ADMINISTRADOR"
                )

                .requestMatchers("/empleado/**")
                .hasAnyRole(
                        "EMPLEADO",
                        "GERENTE",
                        "ADMINISTRADOR"
                )

                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .defaultSuccessUrl("/", true)
                .failureUrl("/?error=true")
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        );

        http.exceptionHandling(exception -> exception
                .accessDeniedPage("/acceso-denegado")
        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}