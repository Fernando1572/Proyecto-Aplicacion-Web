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
 *
 * @author fer_g
 */
@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    private final BCryptPasswordEncoder encoder;
    
    public UsuarioService (UsuarioRepository usuarioRepository, BCryptPasswordEncoder encoder) {
        this.usuarioRepository = usuarioRepository;
        this.encoder = encoder;
    }
    
    public void guardarUsuario(String nombre, String inicio, String password) {
        Usuario usuario = new Usuario();
        
        usuario.setNombre(nombre);
        usuario.setInicio(inicio);
        
        //Encriptar contraseña
        usuario.setContrasena((
            encoder.encode(password))
        );
        
        usuarioRepository.save(usuario);
    }
}
