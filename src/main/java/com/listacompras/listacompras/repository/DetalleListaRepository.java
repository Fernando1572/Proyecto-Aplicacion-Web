/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.listacompras.listacompras.repository;

import java.util.List;
import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.query.Procedure;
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
    
    DetalleLista findByListaAndProducto(Lista lista, Producto producto);
    
    @Procedure(procedureName = "sp_agregar_producto_lista")
    void agregarProductoLista(Integer p_list_id, Integer p_prod_id, Integer p_cantidad, String p_prioridad);
}
