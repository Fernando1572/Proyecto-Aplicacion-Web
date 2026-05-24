/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.listacompras.listacompras.service.UsuarioService;
/**
 *
 * @author fer_g
 */
@Controller
public class RegisterController {
    private final UsuarioService usuarioService;
    
    public RegisterController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    @GetMapping("/register")
    public String mostrarRegistro() {
        return "register";
    }
    
    @PostMapping("/register")
    public String registrarUsuario(@RequestParam String nombre, @RequestParam String inicio, @RequestParam String password) {
        usuarioService.guardarUsuario(nombre, inicio, password);
        
        return "redirect:/login";
    }
}
