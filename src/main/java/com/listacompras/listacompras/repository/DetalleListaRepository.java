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
 * =========================================================
 * REPOSITORIO DE DETALLE LISTA
 * =========================================================
 *
 * Este repositorio permite realizar operaciones CRUD
 * sobre la entidad DetalleLista.
 *
 * También incluye consultas personalizadas para:
 * - Buscar productos por lista
 * - Eliminar productos de una lista
 * - Buscar un detalle específico
 * - Ejecutar procedimientos almacenados (solo hay uno)
 *
 * @author fer_g
*/
public interface DetalleListaRepository extends JpaRepository<DetalleLista, DetalleListaId> {
    
    /**
     * =====================================================
     * BUSCAR DETALLES POR LISTA
     * =====================================================
     *
     * Obtiene todos los productos asociados
     * a una lista específica.
     *
     * @param lista lista a consultar
     * @return lista de detalles
    */
    List<DetalleLista> findByLista(Lista lista);
    
    /**
     * =====================================================
     * ELIMINAR PRODUCTO DE UNA LISTA
     * =====================================================
     *
     * Elimina la relación entre:
     * - una lista
     * - un producto
     *
     * @param lista lista asociada
     * @param producto producto asociado
    */
    @Transactional
    void deleteByListaAndProducto(Lista lista, Producto producto);
    
    /**
     * =====================================================
     * BUSCAR DETALLE ESPECÍFICO
     * =====================================================
     *
     * Busca un registro específico utilizando:
     * - lista
     * - producto
     *
     * @param lista lista asociada
     * @param producto producto asociado
     * @return detalle encontrado
    */
    DetalleLista findByListaAndProducto(Lista lista, Producto producto);
    
    /**
     * =====================================================
     * PROCEDIMIENTO ALMACENADO
     * =====================================================
     *
     * Ejecuta el procedimiento almacenado:
     * sp_agregar_producto_lista
     *
     * Este procedimiento agrega un producto
     * a una lista desde la base de datos.
     *
     * Parámetros:
     * - p_list_id     -> ID de la lista
     * - p_prod_id     -> ID del producto
     * - p_cantidad    -> cantidad
     * - p_prioridad   -> prioridad
     *
     * @param p_list_id ID de la lista
     * @param p_prod_id ID del producto
     * @param p_cantidad cantidad del producto
     * @param p_prioridad prioridad del producto
    */
    @Procedure(procedureName = "sp_agregar_producto_lista")
    void agregarProductoLista(Integer p_list_id, Integer p_prod_id, Integer p_cantidad, String p_prioridad);
}
