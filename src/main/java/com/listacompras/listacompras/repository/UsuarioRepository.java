/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.listacompras.listacompras.model.Usuario;

/**
 * =========================================================
 * REPOSITORIO DE USUARIOS
 * =========================================================
 *
 * Esta interfaz permite realizar operaciones sobre la tabla
 * de usuarios utilizando Spring Data JPA.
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
 * También se define una consulta personalizada para buscar
 * usuarios por su nombre de inicio de sesión.
 *
 * @author fer_g
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    /**
     * =====================================================
     * BUSCAR USUARIO POR INICIO DE SESIÓN
     * =====================================================
     *
     * Busca un usuario utilizando el nombre de inicio
     * de sesión.
     *
     * Spring genera automáticamente la consulta SQL
     * basándose en el nombre del método.
     *
     * @param inicio nombre de inicio de sesión
     * @return Optional con el usuario encontrado
    */
    Optional<Usuario> findByInicio(String inicio);
}
