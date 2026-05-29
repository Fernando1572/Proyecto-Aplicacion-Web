/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * ========================================================= 
 * CONFIGURACIÓN DE SEGURIDAD DE SPRING SECURITY
 * =========================================================
 *
 * Esta clase se encarga de: 
 * - Configurar la autenticación de usuarios.
 * - Definir qué rutas son públicas o privadas. 
 * - Configurar el login personalizado. 
 * - Configurar el cierre de sesión. 
 * - Registrar el codificador de contraseñas.
 *
 * @author fer_g
 */
@Configuration
public class SecurityConfig {

    /**
     * ===================================================== 
     * CODIFICADOR DE CONTRASEÑAS 
     * =====================================================
     *
     * BCryptPasswordEncoder permite almacenar las contraseñas de forma segura
     * utilizando cifrado BCrypt.
     *
     * Spring utilizará automáticamente este Bean cuando sea necesario validar
     * contraseñas.
     *
     * @return instancia de BCryptPasswordEncoder
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * ===================================================== 
     * CONFIGURACIÓN PRINCIPAL DE SEGURIDAD
     * =====================================================
     *
     * Aquí se definen: - Las rutas públicas. 
     * - Las rutas protegidas. 
     * - La página personalizada de login. 
     * - El comportamiento al iniciar y cerrar sesión.
     *
     * @param http objeto de configuración de seguridad HTTP
     * @return cadena de filtros de seguridad configurada
     * @throws Exception posible excepción de configuración
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                /* =================================================
                    CONFIGURACIÓN DE AUTORIZACIÓN
                   =================================================
                    Se definen las rutas que pueden ser accedidas
                    sin iniciar sesión.
                    =================================================
                 */
                .authorizeHttpRequests(auth -> auth
                // Permitir acceso a archivos CSS
                .requestMatchers("/css/**").permitAll()
                // Permitir acceso a imágenes
                .requestMatchers("/img/**").permitAll()
                // Permitir acceso a la página de login
                .requestMatchers("/login").permitAll()
                // Permitir acceso al registro de usuarios
                .requestMatchers("/register").permitAll()
                // Cualquier otra ruta requiere autenticación
                .anyRequest().authenticated()
                )
                /* =================================================
                    CONFIGURACIÓN DEL LOGIN
                   =================================================
                */
                .formLogin(form -> form
                // Página personalizada de login
                .loginPage("/login")
                // Página a la que se redirige al iniciar sesión
                .defaultSuccessUrl("/dashboard", true)
                // Permitir acceso al formulario de login
                .permitAll()
                )
                /* =================================================
                    CONFIGURACIÓN DEL LOGOUT
                   =================================================
                */
                .logout(logout -> logout
                // Redirección al cerrar sesión
                .logoutSuccessUrl("/login?logout")
                );

        // Construcción final de la configuración
        return http.build();
    }
}
