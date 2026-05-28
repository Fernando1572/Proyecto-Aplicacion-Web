/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import java.util.List;
import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.listacompras.listacompras.model.DetalleLista;
import com.listacompras.listacompras.model.DetalleListaId;
import com.listacompras.listacompras.model.Lista;
import com.listacompras.listacompras.model.Producto;
/**
 *
 * @author fer_g
 */
public interface DetalleListaRepository extends JpaRepository<DetalleLista, DetalleListaId> {
    List<DetalleLista> findByLista(Lista lista);
    
    @Transactional
    void deleteByListaAndProducto(Lista lista, Producto producto);
}
