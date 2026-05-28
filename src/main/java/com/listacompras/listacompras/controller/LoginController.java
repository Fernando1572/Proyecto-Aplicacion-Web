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
 * =========================================================
 * CONTROLADOR DE LOGIN Y NAVEGACIÓN PRINCIPAL
 * =========================================================
 *
 * Este controlador se encarga de:
 * - Redireccionar al login.
 * - Mostrar la página de inicio de sesión.
 * - Mostrar el dashboard del usuario autenticado.
 * - Mostrar la página de suscripciones.
 *
 * @author fer_g
 */
@Controller
public class LoginController {
    
    /**
     * =====================================================
     * REPOSITORIO DE USUARIOS
     * =====================================================
     *
     * Se utiliza para consultar información del usuario
     * autenticado desde la base de datos.
    */
    private final UsuarioRepository usuarioRepository;
    
    /**
     * =====================================================
     * CONSTRUCTOR DEL CONTROLADOR
     * =====================================================
     *
     * Inyección de dependencias del repositorio de usuarios.
     *
     * @param usuarioRepository repositorio de usuarios
    */
    public LoginController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    /**
     * =====================================================
     * RUTA PRINCIPAL
     * =====================================================
     *
     * Redirecciona automáticamente al login.
     *
     * Ruta: "/"
     *
     * @return redirección hacia /login
    */
    @GetMapping("/")
    public String inicio() {
        return "redirect:/login";
    }

    /**
     * =====================================================
     * PÁGINA DE LOGIN
     * =====================================================
     *
     * Muestra la vista del formulario de inicio de sesión.
     *
     * Ruta: "/login"
     *
     * @return vista login.html
    */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * =====================================================
     * DASHBOARD PRINCIPAL
     * =====================================================
     *
     * Obtiene el usuario autenticado y envía su nombre
     * a la vista para mostrarlo en pantalla.
     *
     * Ruta: "/dashboard"
     *
     * @param principal usuario autenticado actualmente
     * @param model objeto para enviar datos a la vista
     * @return vista dashboard.html
    */
    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        // Buscar usuario por su nombre de inicio de sesión
        Usuario usuario = usuarioRepository
                .findByInicio(principal.getName())
                .orElse(null);
        
        // Verificar que el usuario exista
        if(usuario != null) {
            
            // Enviar el nombre del usuario a la vista
            model.addAttribute("nombreUsuario",usuario.getNombre());
        }
        
        return "dashboard";
    }
    
    /**
     * =====================================================
     * PÁGINA DE SUSCRIPCIONES
     * =====================================================
     *
     * Muestra la vista de suscripciones.
     *
     * Ruta: "/suscripciones"
     *
     * @return vista suscripciones.html
    */
    @GetMapping("/suscripciones")
    public String suscripciones() {
        return "suscripciones";
    }
}
