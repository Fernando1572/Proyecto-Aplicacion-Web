/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.listacompras.listacompras.model.Producto;

/**
 * =========================================================
 * REPOSITORIO DE PRODUCTOS
 * =========================================================
 *
 * Esta interfaz permite realizar operaciones sobre
 * la tabla de productos utilizando Spring Data JPA.
 *
 * Al extender JpaRepository se obtienen automáticamente
 * métodos para:
 *
 * - Guardar productos
 * - Buscar productos
 * - Actualizar productos
 * - Eliminar productos
 * - Obtener todos los registros
 *
 * Spring genera automáticamente la implementación
 * de este repositorio en tiempo de ejecución.
 *
 * @author fer_g
*/
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    
}
