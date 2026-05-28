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
 * =========================================================
 * REPOSITORIO DE LISTAS
 * =========================================================
 *
 * Esta interfaz permite realizar operaciones sobre
 * la tabla de listas utilizando Spring Data JPA.
 *
 * Al extender JpaRepository se obtienen automáticamente
 * métodos como:
 *
 * - save()
 * - findAll()
 * - findById()
 * - deleteById()
 * - count()
 *
 * También se incluye una consulta personalizada para
 * obtener todas las listas pertenecientes a un usuario.
 *
 * @author fer_g
*/
public interface ListaRepository extends JpaRepository<Lista, Integer> {
    /**
     * =====================================================
     * BUSCAR LISTAS POR USUARIO
     * =====================================================
     *
     * Obtiene todas las listas asociadas a un usuario.
     *
     * Spring genera automáticamente la consulta SQL
     * utilizando el nombre del método.
     *
     * @param usuario usuario propietario de las listas
     * @return lista de listas pertenecientes al usuario
    */
    List<Lista> findByUsuario(Usuario usuario);
}
