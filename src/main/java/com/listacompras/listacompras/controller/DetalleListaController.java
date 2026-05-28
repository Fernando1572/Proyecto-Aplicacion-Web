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
 * =========================================================
 * CONTROLADOR DE DETALLES DE LISTA
 * =========================================================
 *
 * Este controlador se encarga de:
 * - Agregar productos a una lista
 * - Crear productos y agregarlos automáticamente
 * - Eliminar productos de una lista
 * - Editar productos dentro de una lista
 *
 * @author fer_g
*/
@Controller
public class DetalleListaController {

    /**
     * =====================================================
     * REPOSITORIO DE DETALLES
     * =====================================================
    */
    private final DetalleListaRepository detalleRepository;

    /**
     * =====================================================
     * REPOSITORIO DE LISTAS
     * =====================================================
    */
    private final ListaRepository listaRepository;

    /**
     * =====================================================
     * REPOSITORIO DE PRODUCTOS
     * =====================================================
    */
    private final ProductoRepository productoRepository;

    /**
     * =====================================================
     * REPOSITORIO DE CATEGORÍAS
     * =====================================================
    */
    private final CategoriaRepository categoriaRepository;

    /**
     * =====================================================
     * CONSTRUCTOR DEL CONTROLADOR
     * =====================================================
     *
     * Inyección de dependencias de los repositorios.
     *
     * @param detalleRepository repositorio de detalles
     * @param listaRepository repositorio de listas
     * @param productoRepository repositorio de productos
     * @param categoriaRepository repositorio de categorías
    */
    public DetalleListaController(DetalleListaRepository detalleRepository, ListaRepository listaRepository, ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.detalleRepository = detalleRepository;
        this.listaRepository = listaRepository;
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * =====================================================
     * AGREGAR PRODUCTO A UNA LISTA
     * =====================================================
     *
     * Agrega un producto existente a una lista utilizando
     * un procedimiento del repositorio.
     *
     * Ruta: "/listas/{id}/productos"
     *
     * @param id ID de la lista
     * @param productoId ID del producto
     * @param cantidad cantidad del producto
     * @param prioridad prioridad asignada
     * @return redirección a la vista de productos
    */
    @PostMapping("/listas/{id}/productos")
    public String guardarDetalle(@PathVariable Integer id,
            @RequestParam Integer productoId,
            @RequestParam Integer cantidad,
            @RequestParam String prioridad) {
        
        /*
         * Código anterior comentado:
         *
         * Se reemplazó por un procedimiento almacenado
         * en la base de datos.
        */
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
        
        /*
         * Código nueno para llamar
         * al procedimiento almacenado
        */
        detalleRepository.agregarProductoLista(id, productoId, cantidad, prioridad);

        return "redirect:/listas/" + id + "/productos";
    }

    /**
     * =====================================================
     * CREAR Y AGREGAR PRODUCTO NUEVO
     * =====================================================
     *
     * Crea un producto nuevo y automáticamente
     * lo agrega a una lista.
     *
     * Ruta: "/listas/{id}/productos/nuevo"
     *
     * @param id ID de la lista
     * @param nombre nombre del producto
     * @param descripcion descripción del producto
     * @param imagen URL de imagen
     * @param precio precio del producto
     * @param categoriaId ID de la categoría
     * @param cantidad cantidad del producto
     * @param prioridad prioridad asignada
     * @return redirección a la vista de productos
    */
    @PostMapping("/listas/{id}/productos/nuevo")
    public String crearYAgregarProducto(@PathVariable Integer id,
            @RequestParam String nombre,
            @RequestParam(required = false) String descripcion,
            @RequestParam(required = false) String imagen,
            @RequestParam BigDecimal precio,
            @RequestParam Integer categoriaId,
            @RequestParam Integer cantidad,
            @RequestParam String prioridad) {
        
        // =================================================
        // BUSCAR LISTA
        // =================================================
        Lista lista = listaRepository
                .findById(id)
                .orElse(null);

        // =================================================
        // BUSCAR CATEGORÍA
        // =================================================
        Categoria categoria = categoriaRepository
                .findById(categoriaId)
                .orElse(null);

        // =================================================
        // CREAR PRODUCTO
        // =================================================
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setImagen(imagen);
        producto.setPrecio(precio);
        producto.setCategoria(categoria);
        
        // Guardar producto
        productoRepository.save(producto);

        // =================================================
        // CREAR DETALLE DE LISTA
        // =================================================
        DetalleLista detalle = new DetalleLista();
        detalle.setLista(lista);
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrioridad(prioridad);
        detalle.setEstado(false);
        detalle.setPrecio(precio);
        
        // Guardar detalle
        detalleRepository.save(detalle);

        return "redirect:/listas/" + id + "/productos";
    }

    /**
     * =====================================================
     * ELIMINAR PRODUCTO DE UNA LISTA
     * =====================================================
     *
     * Elimina la relación entre un producto y una lista.
     *
     * Ruta:
     * "/listas/{listId}/productos/{prodId}/eliminar"
     *
     * @param listId ID de la lista
     * @param prodId ID del producto
     * @return redirección a la vista de la lista
    */
    @PostMapping("/listas/{listId}/productos/{prodId}/eliminar")
    public String eliminarProducto(@PathVariable Integer listId, @PathVariable Integer prodId) {
        
        // Buscar lista
        Lista lista = listaRepository
                .findById(listId)
                .orElse(null);
        
        // Buscar producto
        Producto producto = productoRepository
                .findById(prodId)
                .orElse(null);
        
        // Eliminar relación
        detalleRepository.deleteByListaAndProducto(lista, producto);
        
        return "redirect:/listas/" + listId;
    }
    
    /**
     * =====================================================
     * MOSTRAR FORMULARIO DE EDICIÓN
     * =====================================================
     *
     * Busca el detalle correspondiente a un producto
     * dentro de una lista y lo envía a la vista.
     *
     * Ruta:
     * "/listas/{listId}/productos/{prodId}/editar"
     *
     * @param listId ID de la lista
     * @param prodId ID del producto
     * @param model objeto para enviar datos a la vista
     * @return vista editar_producto_lista.html
    */
    @GetMapping("/listas/{listId}/productos/{prodId}/editar")
    public String mostrarEditarProducto(@PathVariable Integer listId, @PathVariable Integer prodId, Model model) {
        
        // Buscar lista
        Lista lista = listaRepository
                .findById(listId)
                .orElse(null);
        
        // Buscar producto
        Producto producto = productoRepository
                .findById(prodId)
                .orElse(null);
        
        // Buscar detalle
        DetalleLista detalle = detalleRepository
            .findByListaAndProducto(lista, producto);
        
        // Enviar detalle a la vista
        model.addAttribute("detalle", detalle);
        
        return "editar_producto_lista";
    }
    
    /**
     * =====================================================
     * EDITAR PRODUCTO DENTRO DE UNA LISTA
     * =====================================================
     *
     * Actualiza:
     * - Cantidad
     * - Prioridad
     * - Estado
     *
     * Ruta:
     * "/listas/{listId}/productos/{prodId}/editar"
     *
     * @param listId ID de la lista
     * @param prodId ID del producto
     * @param detalleEditado datos editados
     * @return redirección a la vista de la lista
    */
    @PostMapping("/listas/{listId}/productos/{prodId}/editar")
    public String editarProducto(@PathVariable Integer listId, @PathVariable Integer prodId, @ModelAttribute DetalleLista detalleEditado) {
        
        // Buscar lista
        Lista lista = listaRepository
                .findById(listId)
                .orElse(null);
        
        // Buscar producto
        Producto producto = productoRepository
                .findById(prodId)
                .orElse(null);
        
        // Buscar detalle
        DetalleLista detalle = detalleRepository
            .findByListaAndProducto(lista, producto);
        
        // Actualizar cantidad
        detalle.setCantidad(detalleEditado.getCantidad());
        // Actualizar prioridad
        detalle.setPrioridad(detalleEditado.getPrioridad());
        // Actualizar estado
        detalle.setEstado(detalleEditado.getEstado());
        
        // Guardar cambios
        detalleRepository.save(detalle);
        
        return "redirect:/listas/" + listId;
    }
}
