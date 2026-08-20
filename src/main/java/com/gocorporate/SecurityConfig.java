package com.gocorporate;

import java.sql.Types;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider)
            throws Exception {

        http
                .authenticationProvider(authenticationProvider)
                .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                        "/",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/webjars/**",
                        "/modulos/**",
                        "/error"
                ).permitAll()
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
                )
                .formLogin(form -> form
                .loginPage("/")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .defaultSuccessUrl("/", true)
                .failureUrl("/?error=true")
                .permitAll()
                )
                .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
                )
                .exceptionHandling(exception -> exception
                .accessDeniedPage("/acceso-denegado")
                );

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(
            DataSource dataSource) {

        JdbcTemplate jdbcTemplate
                = new JdbcTemplate(dataSource);

        SimpleJdbcCall procedimiento
                = new SimpleJdbcCall(jdbcTemplate)
                        .withProcedureName("AUTENTICAR_USUARIO")
                        .returningResultSet(
                                "P_RESULTADO",
                                (rs, rowNum) -> {

                                    Map<String, Object> fila
                                    = new java.util.HashMap<>();

                                    fila.put(
                                            "ID_USUARIO",
                                            rs.getObject("ID_USUARIO")
                                    );

                                    fila.put(
                                            "USUARIO",
                                            rs.getObject("USUARIO")
                                    );

                                    fila.put(
                                            "ID_EMPLEADO",
                                            rs.getObject("ID_EMPLEADO")
                                    );

                                    fila.put(
                                            "ID_ROL",
                                            rs.getObject("ID_ROL")
                                    );

                                    fila.put(
                                            "NOMBRE_ROL",
                                            rs.getObject("NOMBRE_ROL")
                                    );

                                    return fila;
                                }
                        );

        return new AuthenticationProvider() {

            @Override
            public Authentication authenticate(
                    Authentication authentication) {

                String usuario
                        = authentication.getName();

                String contrasena
                        = authentication.getCredentials()
                                .toString();

                Map<String, Object> resultado
                        = procedimiento.execute(
                                Map.of(
                                        "P_USUARIO", usuario,
                                        "P_CONTRASENA", contrasena
                                )
                        );

                Number autenticado
                        = (Number) resultado.get(
                                "P_AUTENTICADO"
                        );

                if (autenticado == null
                        || autenticado.intValue() != 1) {

                    throw new BadCredentialsException(
                            "Usuario o contraseña incorrectos"
                    );
                }

                @SuppressWarnings("unchecked")
                List<Map<String, Object>> filas
                        = (List<Map<String, Object>>) resultado.get("P_RESULTADO");

                if (filas == null || filas.isEmpty()) {

                    throw new BadCredentialsException(
                            "Usuario sin información de rol"
                    );
                }

                Map<String, Object> usuarioBD
                        = filas.get(0);

                String nombreUsuario
                        = usuarioBD.get("USUARIO")
                                .toString();

                String nombreRol
                        = usuarioBD.get("NOMBRE_ROL")
                                .toString();

                UsernamePasswordAuthenticationToken token
                        = new UsernamePasswordAuthenticationToken(
                                nombreUsuario,
                                null,
                                List.of(
                                        new SimpleGrantedAuthority(
                                                "ROLE_" + nombreRol
                                        )
                                )
                        );

                token.setDetails(usuarioBD);

                return token;
            }

            @Override
            public boolean supports(
                    Class<?> authentication) {

                return UsernamePasswordAuthenticationToken.class
                        .isAssignableFrom(authentication);
            }
        };
    }
}
