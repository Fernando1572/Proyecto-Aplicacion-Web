/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import com.listacompras.listacompras.model.Usuario;
import com.listacompras.listacompras.repository.UsuarioRepository;

/**
 *
 * @author fer_g
 */
@Controller
public class LoginController {
    
    private final UsuarioRepository usuarioRepository;
    
    public LoginController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    @GetMapping("/")
    public String inicio() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        Usuario usuario = usuarioRepository
                .findByInicio(principal.getName())
                .orElse(null);
        
        if(usuario != null) {
            model.addAttribute("nombreUsuario",usuario.getNombre());
        }
        
        return "dashboard";
    }
    
    @GetMapping("/suscripciones")
    public String suscripciones() {
        return "suscripciones";
    }
}
