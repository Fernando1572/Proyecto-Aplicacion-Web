/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.listacompras.listacompras.model.Usuario;
import com.listacompras.listacompras.repository.UsuarioRepository;

/**
 * =========================================================
 * SERVICIO DE USUARIOS
 * =========================================================
 *
 * Esta clase se encarga de:
 * - Crear nuevos usuarios.
 * - Encriptar contraseñas.
 * - Guardar usuarios en la base de datos.
 *
 * @author fer_g
*/
@Service
public class UsuarioService {
    /**
     * =====================================================
     * REPOSITORIO DE USUARIOS
     * =====================================================
     *
     * Se utiliza para realizar operaciones sobre la tabla
     * de usuarios.
    */
    private final UsuarioRepository usuarioRepository;

    /**
     * =====================================================
     * CODIFICADOR DE CONTRASEÑAS
     * =====================================================
     *
     * BCryptPasswordEncoder permite cifrar contraseñas
     * antes de almacenarlas en la base de datos.
    */
    private final BCryptPasswordEncoder encoder;
    
    /**
     * =====================================================
     * CONSTRUCTOR DEL SERVICIO
     * =====================================================
     *
     * Inyección de dependencias del repositorio y
     * del codificador de contraseñas.
     *
     * @param usuarioRepository repositorio de usuarios
     * @param encoder codificador BCrypt
    */
    public UsuarioService (UsuarioRepository usuarioRepository, BCryptPasswordEncoder encoder) {
        this.usuarioRepository = usuarioRepository;
        this.encoder = encoder;
    }
    
    /**
     * =====================================================
     * GUARDAR NUEVO USUARIO
     * =====================================================
     *
     * Crea un nuevo usuario y almacena su información
     * en la base de datos.
     *
     * La contraseña se guarda cifrada utilizando BCrypt.
     *
     * @param nombre nombre del usuario
     * @param inicio nombre de inicio de sesión
     * @param password contraseña sin cifrar
    */
    public void guardarUsuario(String nombre, String inicio, String password) {
        // Crear objeto usuario
        Usuario usuario = new Usuario();
        
        // Asignar nombre
        usuario.setNombre(nombre);
        // Asignar usuario de inicio de sesión
        usuario.setInicio(inicio);
        
        /* =================================================
           ENCRIPTAR CONTRASEÑA
           =================================================
           La contraseña se cifra antes de guardarse
           para mejorar la seguridad.
         ================================================= 
        */
        usuario.setContrasena((
            encoder.encode(password))
        );
        
        // Guardar usuario en la base de datos
        usuarioRepository.save(usuario);
    }
}
