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
 *
 * @author fer_g
 */
@Controller
public class ListaController {

    private final ListaRepository listaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final DetalleListaRepository detalleListaRepository;
    private final CategoriaRepository categoriaRepository;

    public ListaController(ListaRepository listaRepository, UsuarioRepository usuarioRepository, ProductoRepository productoRepository, DetalleListaRepository detalleListaRepository, CategoriaRepository categoriaRepository) {
        this.listaRepository = listaRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.detalleListaRepository = detalleListaRepository;
        this.categoriaRepository = categoriaRepository;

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

        return "redirect:/listas/" + lista.getId() + "/productos";
    }

    @GetMapping("/listas/{id}/productos")
    public String agregarProductos(@PathVariable Integer id, Model model) {
        Lista lista = listaRepository.findById(id).orElse(null);

        model.addAttribute("lista", lista);

        model.addAttribute("productos", productoRepository.findAll());

        model.addAttribute("detalle", new DetalleLista());

        model.addAttribute("detalles", detalleListaRepository.findByLista(lista));

        model.addAttribute("categorias", categoriaRepository.findAll());

        return "agregar_productos";
    }

    @GetMapping("/listas")
    public String verListas(Authentication auth, Model model) {
        Usuario usuario = usuarioRepository
                .findByInicio(auth.getName())
                .orElse(null);

        model.addAttribute("listas", listaRepository.findByUsuario(usuario));

        return "ver_listas";
    }

    @GetMapping("/listas/{id}")
    public String verProductosLista(@PathVariable Integer id, Model model) {

        Lista lista = listaRepository
                .findById(id)
                .orElse(null);

        model.addAttribute("lista", lista);

        model.addAttribute("detalles", detalleListaRepository.findByLista(lista));

        return "ver_productos_lista";
    }
}
