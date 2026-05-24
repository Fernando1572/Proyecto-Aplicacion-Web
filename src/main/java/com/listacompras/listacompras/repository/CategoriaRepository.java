/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.listacompras.listacompras.model.Categoria;
/**
 *
 * @author fer_g
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{
    
}
