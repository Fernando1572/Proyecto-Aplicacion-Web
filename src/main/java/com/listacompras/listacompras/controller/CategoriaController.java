/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.listacompras.listacompras.model.Categoria;
import com.listacompras.listacompras.repository.CategoriaRepository;

/**
 *
 * @author fer_g
 */
@Controller
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping("/categorias/crear")
    public String mostrarFormulario(Model model) {

        model.addAttribute("categoria", new Categoria());

        return "crear_categoria";
    }

    @PostMapping("/categorias/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        categoriaRepository.save(categoria);

        return "redirect:/dashboard";
    }
    
    @GetMapping("/categorias")
    public String verCategorias(Model model) {
        model.addAttribute("categorias", categoriaRepository.findAll());
        
        return "ver_categorias";
    }
}
