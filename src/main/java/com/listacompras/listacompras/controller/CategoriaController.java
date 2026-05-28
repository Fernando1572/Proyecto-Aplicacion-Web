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
 * =========================================================
 * CONTROLADOR DE CATEGORÍAS
 * =========================================================
 *
 * Este controlador se encarga de:
 * - Mostrar el formulario para crear categorías.
 * - Guardar nuevas categorías.
 * - Mostrar todas las categorías registradas.
 *
 * @author fer_g
 */
@Controller
public class CategoriaController {

    /**
     * =====================================================
     * REPOSITORIO DE CATEGORÍAS
     * =====================================================
     *
     * Se utiliza para realizar operaciones sobre
     * la tabla de categorías.
    */
    private final CategoriaRepository categoriaRepository;

    /**
     * =====================================================
     * CONSTRUCTOR DEL CONTROLADOR
     * =====================================================
     *
     * Inyección de dependencias del repositorio
     * de categorías.
     *
     * @param categoriaRepository repositorio de categorías
    */
    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * =====================================================
     * MOSTRAR FORMULARIO DE CREACIÓN
     * =====================================================
     *
     * Crea un objeto vacío de tipo Categoria y lo envía
     * a la vista para enlazarlo con el formulario.
     *
     * Ruta: "/categorias/crear"
     *
     * @param model objeto para enviar datos a la vista
     * @return vista crear_categoria.html
    */
    @GetMapping("/categorias/crear")
    public String mostrarFormulario(Model model) {

        // Enviar objeto vacío a la vista
        model.addAttribute("categoria", new Categoria());

        return "crear_categoria";
    }

    /**
     * =====================================================
     * GUARDAR CATEGORÍA
     * =====================================================
     *
     * Recibe los datos enviados desde el formulario
     * y guarda la categoría en la base de datos.
     *
     * Ruta: "/categorias/guardar"
     *
     * @param categoria objeto categoría recibido del formulario
     * @return redirección al dashboard
    */
    @PostMapping("/categorias/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        
        // Guardar categoría
        categoriaRepository.save(categoria);

        // Redireccionar al dashboard
        return "redirect:/dashboard";
    }
    
    /**
     * =====================================================
     * MOSTRAR LISTA DE CATEGORÍAS
     * =====================================================
     *
     * Obtiene todas las categorías registradas y las envía
     * a la vista para mostrarlas en pantalla.
     *
     * Ruta: "/categorias"
     *
     * @param model objeto para enviar datos a la vista
     * @return vista ver_categorias.html
    */
    @GetMapping("/categorias")
    public String verCategorias(Model model) {
        
        // Obtener todas las categorías
        model.addAttribute("categorias", categoriaRepository.findAll());
        
        return "ver_categorias";
    }
}
