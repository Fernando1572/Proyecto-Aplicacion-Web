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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.security.core.Authentication;

import com.listacompras.listacompras.model.Lista;
import com.listacompras.listacompras.model.Usuario;
import com.listacompras.listacompras.model.DetalleLista;

import com.listacompras.listacompras.repository.ListaRepository;
import com.listacompras.listacompras.repository.UsuarioRepository;
import com.listacompras.listacompras.repository.ProductoRepository;
import com.listacompras.listacompras.repository.DetalleListaRepository;
import com.listacompras.listacompras.repository.CategoriaRepository;

/**
 * =========================================================
 * CONTROLADOR DE LISTAS
 * =========================================================
 *
 * Este controlador se encarga de:
 * - Crear listas de compras.
 * - Guardar listas.
 * - Agregar productos a una lista.
 * - Mostrar listas del usuario.
 * - Mostrar productos de una lista específica.
 *
 * @author fer_g
*/
@Controller
public class ListaController {

    /**
     * =====================================================
     * REPOSITORIOS
     * =====================================================
     *
     * Se utilizan para acceder y manipular información
     * en la base de datos.
    */
    private final ListaRepository listaRepository;                  //Repositorio de tabla lista
    private final UsuarioRepository usuarioRepository;              //Repositorio de tabla usuario
    private final ProductoRepository productoRepository;            //Repositorio de tabla producto
    private final DetalleListaRepository detalleListaRepository;    //Repositorio de detalleLista (tabla intermedia)
    private final CategoriaRepository categoriaRepository;          //Repositorio de tabla categoría

    /**
     * =====================================================
     * CONSTRUCTOR DEL CONTROLADOR
     * =====================================================
     *
     * Inyección de dependencias de los repositorios.
     *
     * @param listaRepository repositorio de listas
     * @param usuarioRepository repositorio de usuarios
     * @param productoRepository repositorio de productos
     * @param detalleListaRepository repositorio de detalles
     * @param categoriaRepository repositorio de categorías
    */
    public ListaController(ListaRepository listaRepository, 
            UsuarioRepository usuarioRepository, 
            ProductoRepository productoRepository, 
            DetalleListaRepository detalleListaRepository, 
            CategoriaRepository categoriaRepository) {
        this.listaRepository = listaRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.detalleListaRepository = detalleListaRepository;
        this.categoriaRepository = categoriaRepository;

    }

    /**
     * =====================================================
     * MOSTRAR FORMULARIO DE CREACIÓN
     * =====================================================
     *
     * Envía un objeto vacío de tipo Lista a la vista
     * para crear una nueva lista.
     *
     * Ruta: "/listas/crear"
     *
     * @param model objeto para enviar datos a la vista
     * @return vista crear_lista.html
    */
    @GetMapping("/listas/crear")
    public String crearLista(Model model) {
        // Enviar objeto vacío al formulario
        model.addAttribute("lista", new Lista());

        return "crear_lista";
    }

    /**
     * =====================================================
     * GUARDAR LISTA
     * =====================================================
     *
     * Guarda una nueva lista asociada al usuario autenticado.
     *
     * Se asignan automáticamente:
     * - Usuario propietario
     * - Estado inicial
     * - Fecha actual
     * - Total inicial en cero
     *
     * Ruta: "/listas/guardar"
     *
     * @param lista objeto lista recibido del formulario
     * @param principal usuario autenticado
     * @return redirección a la pantalla de agregar productos
    */
    @PostMapping("/listas/guardar")
    public String guardarLista(@ModelAttribute Lista lista, 
            Principal principal) {

        // Buscar usuario autenticado
        Usuario usuario = usuarioRepository.findByInicio(
                principal.getName())
                .orElse(null);

        // Asignar usuario a la lista
        lista.setUsuario(usuario);
        
        // Estado inicial de la lista
        lista.setEstado(false);
        
        // Fecha actual
        lista.setFecha(LocalDate.now());
        
        // Total inicial en cero
        lista.setTotal(BigDecimal.ZERO);
        
        // Guardar lista
        listaRepository.save(lista);
        
        // Redireccionar a agregar productos
        return "redirect:/listas/" + lista.getId() + "/productos";
    }

    /**
     * =====================================================
     * AGREGAR PRODUCTOS A UNA LISTA
     * =====================================================
     *
     * Muestra la vista donde se pueden agregar productos
     * a una lista específica.
     *
     * También envía:
     * - La lista actual
     * - Todos los productos
     * - Detalles actuales de la lista
     * - Categorías disponibles
     *
     * Ruta: "/listas/{id}/productos"
     *
     * @param id ID de la lista
     * @param model objeto para enviar datos a la vista
     * @return vista agregar_productos.html
    */
    @GetMapping("/listas/{id}/productos")
    public String agregarProductos(@PathVariable Integer id, Model model) {
        
        // Buscar lista por ID
        Lista lista = listaRepository.findById(id).orElse(null);

        // Enviar lista actual
        model.addAttribute("lista", lista);

        // Enviar todos los productos
        model.addAttribute("productos", productoRepository.findAll());

        // Objeto vacío para el formulario
        model.addAttribute("detalle", new DetalleLista());

        // Detalles actuales de la lista
        model.addAttribute("detalles", detalleListaRepository.findByLista(lista));

        // Categorías disponibles
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "agregar_productos";
    }

    /**
     * =====================================================
     * MOSTRAR LISTAS DEL USUARIO
     * =====================================================
     *
     * Obtiene todas las listas pertenecientes
     * al usuario autenticado.
     *
     * Ruta: "/listas"
     *
     * @param auth usuario autenticado
     * @param model objeto para enviar datos a la vista
     * @return vista ver_listas.html
    */
    @GetMapping("/listas")
    public String verListas(Authentication auth, Model model) {
        
        // Buscar usuario autenticado
        Usuario usuario = usuarioRepository
                .findByInicio(auth.getName())
                .orElse(null);

        // Obtener listas del usuario
        model.addAttribute("listas", listaRepository.findByUsuario(usuario));

        return "ver_listas";
    }

    /**
     * =====================================================
     * VER PRODUCTOS DE UNA LISTA
     * =====================================================
     *
     * Muestra todos los productos pertenecientes
     * a una lista específica.
     *
     * Ruta: "/listas/{id}"
     *
     * @param id ID de la lista
     * @param model objeto para enviar datos a la vista
     * @return vista ver_productos_lista.html
    */
    @GetMapping("/listas/{id}")
    public String verProductosLista(@PathVariable Integer id, Model model) {

        // Buscar lista
        Lista lista = listaRepository
                .findById(id)
                .orElse(null);

        // Enviar lista
        model.addAttribute("lista", lista);

        // Enviar productos/detalles de la lista
        model.addAttribute("detalles", detalleListaRepository.findByLista(lista));

        return "ver_productos_lista";
    }
}
