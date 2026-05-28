/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * =========================================================
 * CLASE ID COMPUESTA PARA DETALLE LISTA
 * =========================================================
 *
 * Esta clase representa la llave primaria compuesta
 * de la entidad DetalleLista.
 *
 * La llave está formada por:
 * - ID de la lista
 * - ID del producto
 *
 * Implementa Serializable porque JPA lo requiere
 * para las claves compuestas.
 *
 * @author fer_g
*/
public class DetalleListaId implements Serializable {

    /**
     * =====================================================
     * ID DE LA LISTA
     * =====================================================
    */
    private Integer lista;
    
    /**
     * =====================================================
     * ID DEL PRODUCTO
     * =====================================================
    */
    private Integer producto;

    /**
     * =====================================================
     * CONSTRUCTOR VACÍO
     * =====================================================
     *
     * Necesario para JPA.
    */
    public DetalleListaId() {
        
    }

    /**
     * =====================================================
     * CONSTRUCTOR CON PARÁMETROS
     * =====================================================
     *
     * Inicializa ambos IDs de la llave compuesta.
     *
     * @param lista ID de la lista
     * @param producto ID del producto
    */
    public DetalleListaId(Integer lista, Integer producto) {
        this.lista = lista;
        this.producto = producto;
    }
    
    /**
     * =====================================================
     * MÉTODO EQUALS
     * =====================================================
     *
     * Compara si dos objetos DetalleListaId
     * son iguales.
     *
     * Se comparan:
     * - lista
     * - producto
     *
     * @param o objeto a comparar
     * @return true si ambos objetos son iguales
    */
    @Override
    public boolean equals(Object o) {
        
        // Verifica si son la misma referencia
        if(this == o) {
            return true;
        }
        
        // Verifica si el objeto es nulo
        // o de otra clase
        if(o == null || getClass() != o.getClass()) {
            return false;
        }
        
        // Conversión de objeto
        DetalleListaId that = (DetalleListaId) o;
        
        // Comparación de atributos
        return Objects.equals(lista, that.lista) && Objects.equals(producto, that.producto);
    }
    
    /**
     * =====================================================
     * MÉTODO HASHCODE
     * =====================================================
     *
     * Genera un código hash basado en:
     * - lista
     * - producto
     *
     * Necesario para trabajar correctamente
     * con colecciones y claves compuestas.
     *
     * @return código hash
    */
    @Override
    public int hashCode() {
        return Objects.hash(lista, producto);
    }
    
    // =====================================================
    // GETTERS Y SETTERS
    // =====================================================

    /**
     * Obtiene el ID de la lista.
     *
     * @return ID de la lista
    */
    public Integer getLista() {
        return lista;
    }

    /**
     * Asigna el ID de la lista.
     *
     * @param lista ID de la lista
    */
    public void setLista(Integer lista) {
        this.lista = lista;
    }

    /**
     * Obtiene el ID del producto.
     *
     * @return ID del producto
    */
    public Integer getProducto() {
        return producto;
    }

    /**
     * Asigna el ID del producto.
     *
     * @param producto ID del producto
    */
    public void setProducto(Integer producto) {
        this.producto = producto;
    }
    
}
