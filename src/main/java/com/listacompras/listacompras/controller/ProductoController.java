/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.listacompras.listacompras.model.Producto;
import com.listacompras.listacompras.repository.CategoriaRepository;
import com.listacompras.listacompras.repository.ProductoRepository;
/**
 *
 * @author fer_g
 */
@Controller
public class ProductoController {
    private final ProductoRepository productoRepository;
    
    private final CategoriaRepository categoriaRepository;
    
    public ProductoController(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }
    
    //FORMULARIO
    @GetMapping("/productos/crear")
    public String crearProducto(Model model) {
        model.addAttribute("producto", new Producto());
        
        model.addAttribute("categorias", categoriaRepository.findAll());
        
        return "crear_producto";
    }
    
    //GUARDAR
    @PostMapping("/productos/guardar")
    public String guardarProductos(@ModelAttribute Producto producto) {
        productoRepository.save(producto);
        
        return "redirect:/dashboard";
    }
}
