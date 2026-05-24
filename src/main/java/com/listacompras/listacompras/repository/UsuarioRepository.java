/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.listacompras.listacompras.model.Usuario;
/**
 *
 * @author fer_g
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByInicio(String inicio);
}
