/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.listacompras.listacompras.model.Producto;
import com.listacompras.listacompras.repository.CategoriaRepository;
import com.listacompras.listacompras.repository.ProductoRepository;

/**
 * =========================================================
 * CONTROLADOR DE PRODUCTOS
 * =========================================================
 *
 * Este controlador se encarga de:
 * - Crear productos
 * - Guardar productos
 * - Editar productos
 * - Mostrar formularios relacionados con productos
 *
 * @author fer_g
*/
@Controller
public class ProductoController {
    /**
     * =====================================================
     * REPOSITORIO DE PRODUCTOS
     * =====================================================
     *
     * Permite realizar operaciones CRUD
     * sobre la tabla de productos.
    */
    private final ProductoRepository productoRepository;
    
    /**
     * =====================================================
     * REPOSITORIO DE CATEGORÍAS
     * =====================================================
     *
     * Permite obtener las categorías
     * disponibles para asignarlas a productos.
    */
    private final CategoriaRepository categoriaRepository;
    
    /**
     * =====================================================
     * CONSTRUCTOR DEL CONTROLADOR
     * =====================================================
     *
     * Inyección de dependencias de los repositorios.
     *
     * @param productoRepository repositorio de productos
     * @param categoriaRepository repositorio de categorías
    */
    public ProductoController(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }
    
    /**
     * =====================================================
     * MOSTRAR FORMULARIO DE CREACIÓN
     * =====================================================
     *
     * Envía:
     * - Un objeto vacío de tipo Producto
     * - Todas las categorías disponibles
     *
     * Ruta: "/productos/crear"
     *
     * @param model objeto para enviar datos a la vista
     * @return vista crear_producto.html
    */
    @GetMapping("/productos/crear")
    public String crearProducto(Model model) {
        
        // Objeto vacío para el formulario
        model.addAttribute("producto", new Producto());
        
        // Lista de categorías disponibles
        model.addAttribute("categorias", categoriaRepository.findAll());
        
        return "crear_producto";
    }
    
    /**
     * =====================================================
     * GUARDAR PRODUCTO
     * =====================================================
     *
     * Guarda un nuevo producto en la base de datos.
     *
     * Ruta: "/productos/guardar"
     *
     * @param producto producto recibido del formulario
     * @return redirección al dashboard
    */
    @PostMapping("/productos/guardar")
    public String guardarProductos(@ModelAttribute Producto producto) {
        
        // Guardar producto
        productoRepository.save(producto);
        
        return "redirect:/dashboard";
    }
    
    /**
     * =====================================================
     * MOSTRAR FORMULARIO DE EDICIÓN
     * =====================================================
     *
     * Busca un producto por ID y envía la información
     * a la vista para editarlo.
     *
     * También envía todas las categorías disponibles.
     *
     * Ruta: "/productos/{id}/editar"
     *
     * @param id ID del producto
     * @param model objeto para enviar datos a la vista
     * @return vista editar_producto.html
    */
    @GetMapping("/productos/{id}/editar")
    public String mostrarEditarProducto(@PathVariable Integer id, Model model) {
        
        // Buscar producto por ID
        Producto producto = productoRepository
                .findById(id)
                .orElse(null);
        
        // Enviar producto
        model.addAttribute("producto", producto);
        
        // Enviar categorías
        model.addAttribute("categorias", categoriaRepository.findAll());
        
        return "editar_producto";
    }
    
    /**
     * =====================================================
     * EDITAR PRODUCTO
     * =====================================================
     *
     * Actualiza los datos de un producto existente.
     *
     * Ruta: "/productos/{id}/editar"
     *
     * @param id ID del producto
     * @param productoEditado datos editados del producto
     * @return redirección a la lista de listas
    */
    @PostMapping("/productos/{id}/editar")
    public String editarProducto(@PathVariable Integer id, @ModelAttribute Producto productoEditado) {
        
        // Buscar producto original
        Producto producto = productoRepository
                .findById(id)
                .orElse(null);
        
        // Actualizar nombre
        producto.setNombre(productoEditado.getNombre());
        // Actualizar descripción
        producto.setDescripcion(productoEditado.getDescripcion());
        // Actualizar imagen
        producto.setImagen(productoEditado.getImagen());
        // Actualizar precio
        producto.setPrecio(productoEditado.getPrecio());
        // Actualizar categoría
        producto.setCategoria(productoEditado.getCategoria());
        
        // Guardar cambios
        productoRepository.save(producto);
        
        return "redirect:/listas";
    }
}
