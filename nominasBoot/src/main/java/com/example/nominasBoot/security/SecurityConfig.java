package com.example.nominasBoot.security;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad de la aplicación. Define dos cadenas de
 * filtros: una para la API REST (HTTP Basic, sin sesión) y otra para las
 * páginas web (formulario de login).
 *
 * @author Juan Miguel Silva Martín
 * @version 3.0
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Codificador de contraseñas BCrypt.
     *
     * @return codificador de contraseñas
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Cadena de filtros de la API REST ({@code /api/**}): autenticación HTTP
     * Basic, sin sesión. El salario solo lo puede consultar un ADMIN.
     *
     * @param http configurador de seguridad HTTP
     * @return cadena de filtros
     * @throws Exception si falla la configuración
     */
    @Bean
    @Order(1)
    public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/api/**")
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/empleados/*/salario").hasRole("ADMIN")
                .anyRequest().hasAnyRole("USER", "ADMIN"))
                .httpBasic(withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }

    /**
     * Cadena de filtros de las páginas web: formulario de login, logout y
     * acceso al salario restringido a ADMIN.
     *
     * @param http configurador de seguridad HTTP
     * @return cadena de filtros
     * @throws Exception si falla la configuración
     */
    @Bean
    @Order(2)
    public SecurityFilterChain webFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/error", "/css/**").permitAll()
                .requestMatchers("/empleados/salario",
                        "/empleados/mostrarSalario").hasRole("ADMIN")
                .anyRequest().authenticated())
                .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll())
                .logout(logout -> logout
                .logoutSuccessUrl("/login?logout"));
        return http.build();
    }
}