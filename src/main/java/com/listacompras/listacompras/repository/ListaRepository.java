/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.listacompras.listacompras.model.Lista;
import com.listacompras.listacompras.model.Usuario;
/**
 *
 * @author fer_g
 */
public interface ListaRepository extends JpaRepository<Lista, Integer> {
    List<Lista> findByUsuario(Usuario usuario);
}
