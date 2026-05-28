/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import com.listacompras.listacompras.model.*;
import com.listacompras.listacompras.repository.*;

/**
 *
 * @author fer_g
 */
@Controller
public class DetalleListaController {

    private final DetalleListaRepository detalleRepository;

    private final ListaRepository listaRepository;

    private final ProductoRepository productoRepository;

    private final CategoriaRepository categoriaRepository;

    public DetalleListaController(DetalleListaRepository detalleRepository, ListaRepository listaRepository, ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.detalleRepository = detalleRepository;
        this.listaRepository = listaRepository;
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @PostMapping("/listas/{id}/productos")
    public String guardarDetalle(@PathVariable Integer id,
            @RequestParam Integer productoId,
            @RequestParam Integer cantidad,
            @RequestParam String prioridad) {
        /*Lista lista = listaRepository.findById(id).orElse(null);

        Producto producto = productoRepository.findById(productoId).orElse(null);

        DetalleLista detalle = new DetalleLista();

        detalle.setLista(lista);
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrioridad(prioridad);
        detalle.setPrioridad(prioridad);
        detalle.setEstado(false);
        detalle.setPrecio(producto.getPrecio());

        detalleRepository.save(detalle);*/
        
        detalleRepository.agregarProductoLista(id, productoId, cantidad, prioridad);

        return "redirect:/listas/" + id + "/productos";
    }

    @PostMapping("/listas/{id}/productos/nuevo")
    public String crearYAgregarProducto(@PathVariable Integer id,
            @RequestParam String nombre,
            @RequestParam(required = false) String descripcion,
            @RequestParam(required = false) String imagen,
            @RequestParam BigDecimal precio,
            @RequestParam Integer categoriaId,
            @RequestParam Integer cantidad,
            @RequestParam String prioridad) {
        //BUSCAR LISTA
        Lista lista = listaRepository
                .findById(id)
                .orElse(null);

        //BUSCAR CATEGORIA
        Categoria categoria = categoriaRepository
                .findById(categoriaId)
                .orElse(null);

        // CREAR PRODUCTO
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setImagen(imagen);
        producto.setPrecio(precio);
        producto.setCategoria(categoria);
        productoRepository.save(producto);

        // CREAR DETALLE
        DetalleLista detalle = new DetalleLista();
        detalle.setLista(lista);
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrioridad(prioridad);
        detalle.setEstado(false);
        detalle.setPrecio(precio);
        detalleRepository.save(detalle);

        return "redirect:/listas/" + id + "/productos";
    }

    @PostMapping("/listas/{listId}/productos/{prodId}/eliminar")
    public String eliminarProducto(@PathVariable Integer listId, @PathVariable Integer prodId) {
        Lista lista = listaRepository
                .findById(listId)
                .orElse(null);
        Producto producto = productoRepository
                .findById(prodId)
                .orElse(null);
        
        detalleRepository.deleteByListaAndProducto(lista, producto);
        
        return "redirect:/listas/" + listId;
    }
    
    @GetMapping("/listas/{listId}/productos/{prodId}/editar")
    public String mostrarEditarProducto(@PathVariable Integer listId, @PathVariable Integer prodId, Model model) {
        Lista lista = listaRepository
                .findById(listId)
                .orElse(null);
        Producto producto = productoRepository
                .findById(prodId)
                .orElse(null);
        
        DetalleLista detalle = detalleRepository
            .findByListaAndProducto(lista, producto);
        
        model.addAttribute("detalle", detalle);
        
        return "editar_producto_lista";
    }
    
    @PostMapping("/listas/{listId}/productos/{prodId}/editar")
    public String editarProducto(@PathVariable Integer listId, @PathVariable Integer prodId, @ModelAttribute DetalleLista detalleEditado) {
        Lista lista = listaRepository
                .findById(listId)
                .orElse(null);
        Producto producto = productoRepository
                .findById(prodId)
                .orElse(null);
        
        DetalleLista detalle = detalleRepository
            .findByListaAndProducto(lista, producto);
        
        detalle.setCantidad(detalleEditado.getCantidad());
        detalle.setPrioridad(detalleEditado.getPrioridad());
        detalle.setEstado(detalleEditado.getEstado());
        
        detalleRepository.save(detalle);
        
        return "redirect:/listas/" + listId;
    }
}
