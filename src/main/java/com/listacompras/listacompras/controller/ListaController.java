/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.listacompras.listacompras.model.Lista;
import com.listacompras.listacompras.model.Usuario;
import com.listacompras.listacompras.repository.ListaRepository;
import com.listacompras.listacompras.repository.UsuarioRepository;

/**
 *
 * @author fer_g
 */
@Controller
public class ListaController {
    private final ListaRepository listaRepository;
    private final UsuarioRepository usuarioRepository;
    
    public ListaController(ListaRepository listaRepository, UsuarioRepository usuarioRepository) {
        this.listaRepository = listaRepository;
        this.usuarioRepository = usuarioRepository;
    }
    
    // FORMULARIO
    
    @GetMapping("/listas/crear")
    public String crearLista(Model model) {
        model.addAttribute("lista", new Lista());
        
        return "crear_lista";
    }
    
    // GUARDAR
    @PostMapping("/listas/guardar")
    public String guardarLista(@ModelAttribute Lista lista, Principal principal) {
        
        Usuario usuario = usuarioRepository.findByInicio(
                principal.getName())
                .orElse(null);
        
        lista.setUsuario(usuario);
        lista.setEstado(false);
        lista.setFecha(LocalDate.now());
        lista.setTotal(BigDecimal.ZERO);
        listaRepository.save(lista);
        
        return "redirect:/dashboard";
    }
}
