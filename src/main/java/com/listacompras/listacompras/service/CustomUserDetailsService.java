/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.service;

import java.util.Collections;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import com.listacompras.listacompras.model.Usuario;
import com.listacompras.listacompras.repository.UsuarioRepository;

/**
 * =========================================================
 * SERVICIO PERSONALIZADO DE AUTENTICACIÓN
 * =========================================================
 *
 * Esta clase implementa UserDetailsService para permitir
 * que Spring Security obtenga la información de los usuarios
 * desde la base de datos.
 *
 * Se encarga de:
 * - Buscar usuarios por nombre de inicio de sesión.
 * - Validar si existen.
 * - Retornar los datos necesarios para la autenticación.
 *
 * @author fer_g
*/
@Service
public class CustomUserDetailsService implements UserDetailsService {

    /**
     * =====================================================
     * REPOSITORIO DE USUARIOS
     * =====================================================
     *
     * Se utiliza para consultar usuarios en la base de datos.
    */
    private final UsuarioRepository usuarioRepository;

    /**
     * =====================================================
     * CONSTRUCTOR DEL SERVICIO
     * =====================================================
     *
     * Inyección de dependencias del repositorio.
     *
     * @param usuarioRepository repositorio de usuarios
    */
    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * =====================================================
     * CARGAR USUARIO POR NOMBRE DE USUARIO
     * =====================================================
     *
     * Método utilizado por Spring Security para buscar
     * un usuario durante el proceso de autenticación.
     *
     * Si el usuario no existe, se lanza una excepción.
     *
     * @param username nombre de inicio de sesión
     * @return objeto UserDetails con los datos del usuario
     * @throws UsernameNotFoundException si el usuario no existe
    */
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        
        // Buscar usuario en la base de datos
        Usuario usuario = usuarioRepository.findByInicio(username)
                
                // Lanzar excepción si no existe
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuario no encontrado"));
        
        // Retornar usuario compatible con Spring Security
        return new User(
                usuario.getInicio(),        // Nombre de usuario
                usuario.getContrasena(),    // Contraseña cifrada
                Collections.emptyList()     // Lista de roles/permisos vacía
        );
    }
}