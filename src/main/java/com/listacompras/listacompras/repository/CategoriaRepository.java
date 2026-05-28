/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.listacompras.listacompras.model.Categoria;

/**
 * =========================================================
 * REPOSITORIO DE CATEGORÍAS
 * =========================================================
 * 
 * Esta interfaz permite realizar operaciones CRUD
 * (Crear, Leer, Actualizar y Eliminar) sobre la entidad
 * Categoria utilizando Spring Data JPA.
 * 
 * Al extender JpaRepository, Spring genera automáticamente
 * métodos como:
 * 
 * - save()
 * - findById()
 * - findAll()
 * - deleteById()
 * 
 * Además, se pueden agregar métodos personalizados
 * para búsquedas específicas si son necesarios.
 * 
 * =========================================================
 * ENTIDAD: Categoria
 * TIPO DE ID: Integer
 * =========================================================
 * 
 * @author fer_g
*/
public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{
    
}
