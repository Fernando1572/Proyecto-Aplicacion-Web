/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.listacompras.listacompras.service.UsuarioService;

/**
 * =========================================================
 * CONTROLADOR DE REGISTRO DE USUARIOS
 * =========================================================
 *
 * Este controlador se encarga de:
 * - Mostrar el formulario de registro.
 * - Procesar el registro de nuevos usuarios.
 * - Guardar usuarios en la base de datos.
 *
 * @author fer_g
*/
@Controller
public class RegisterController {
    /**
     * =====================================================
     * SERVICIO DE USUARIOS
     * =====================================================
     *
     * Se utiliza para guardar nuevos usuarios.
    */
    private final UsuarioService usuarioService;
    
    /**
     * =====================================================
     * CONSTRUCTOR DEL CONTROLADOR
     * =====================================================
     *
     * Inyección de dependencias del servicio de usuarios.
     *
     * @param usuarioService servicio encargado de usuarios
    */
    public RegisterController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    /**
     * =====================================================
     * MOSTRAR FORMULARIO DE REGISTRO
     * =====================================================
     *
     * Muestra la vista del formulario para crear usuarios.
     *
     * Ruta: "/register"
     *
     * @return vista register.html
    */
    @GetMapping("/register")
    public String mostrarRegistro() {
        return "register";
    }
    /**
     * =====================================================
     * REGISTRAR NUEVO USUARIO
     * =====================================================
     *
     * Obtiene los datos enviados desde el formulario
     * y los guarda utilizando el servicio de usuarios.
     *
     * Después del registro redirecciona al login.
     *
     * Ruta: "/register"
     *
     * @param nombre nombre del usuario
     * @param inicio nombre de inicio de sesión
     * @param password contraseña del usuario
     * @return redirección hacia login
    */
    @PostMapping("/register")
    public String registrarUsuario(@RequestParam String nombre, @RequestParam String inicio, @RequestParam String password) {
        // Guardar nuevo usuario
        usuarioService.guardarUsuario(nombre, inicio, password);
        
        // Redireccionar al login
        return "redirect:/login";
    }
}
