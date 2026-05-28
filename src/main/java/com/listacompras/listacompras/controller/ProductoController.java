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
import java.math.BigDecimal;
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
    
    //EDITAR
    @GetMapping("/productos/{id}/editar")
    public String mostrarEditarProducto(@PathVariable Integer id, Model model) {
        Producto producto = productoRepository
                .findById(id)
                .orElse(null);
        
        model.addAttribute("producto", producto);
        
        model.addAttribute("categorias", categoriaRepository.findAll());
        
        return "editar_producto";
    }
    
    @PostMapping("/productos/{id}/editar")
    public String editarProducto(@PathVariable Integer id, @ModelAttribute Producto productoEditado) {
        Producto producto = productoRepository
                .findById(id)
                .orElse(null);
        
        producto.setNombre(productoEditado.getNombre());
        producto.setDescripcion(productoEditado.getDescripcion());
        producto.setImagen(productoEditado.getImagen());
        producto.setPrecio(productoEditado.getPrecio());
        producto.setCategoria(productoEditado.getCategoria());
        
        productoRepository.save(producto);
        
        return "redirect:/listas";
    }
}
