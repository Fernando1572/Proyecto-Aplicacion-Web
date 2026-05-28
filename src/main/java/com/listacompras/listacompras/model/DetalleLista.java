/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.math.BigDecimal;

import jakarta.persistence.*;

/**
 * =========================================================
 * ENTIDAD DETALLE LISTA
 * =========================================================
 *
 * Esta entidad representa la relación entre:
 * - Una lista de compras
 * - Un producto
 *
 * Además, almacena información adicional como:
 * - Precio histórico
 * - Prioridad
 * - Cantidad
 * - Estado del producto
 *
 * La llave primaria es compuesta:
 * - list_id
 * - prod_id
 *
 * @author fer_g
*/
@Entity
@IdClass(DetalleListaId.class)
@Table(name = "detalle_lista")
public class DetalleLista {
    
    /**
     * =====================================================
     * RELACIÓN CON LISTA
     * =====================================================
     *
     * Una lista contiene muchos productos
     * Parte de la llave primaria compuesta.
    */
    @Id
    @ManyToOne
    @JoinColumn(name = "list_id")
    private Lista lista;
    
    /**
     * =====================================================
     * RELACIÓN CON PRODUCTO
     * =====================================================
     *
     * Un producto pertenece a muchas tablas
     * Parte de la llave primaria compuesta.
    */
    @Id
    @ManyToOne
    @JoinColumn(name = "prod_id")
    private Producto producto;
    
    /**
     * =====================================================
     * PRECIO HISTÓRICO
     * =====================================================
     *
     * Guarda el precio del producto al momento
     * de agregarlo a la lista.
    */
    @Column(name = "prod_precio", precision = 10, scale = 2)
    private BigDecimal precio;
    
    /**
     * =====================================================
     * PRIORIDAD DEL PRODUCTO
     * =====================================================
     *
     * Indica la importancia del producto dentro
     * de la lista.
    */
    @Column(name = "prod_prioridad", nullable = false, length = 8)
    private String prioridad;
    
    /**
     * =====================================================
     * CANTIDAD DEL PRODUCTO
     * =====================================================
     *
     * Cantidad requerida del producto.
    */
    @Column(name = "prod_cantidad", nullable = false)
    private Integer cantidad;
    
    /**
     * =====================================================
     * ESTADO DEL PRODUCTO
     * =====================================================
     *
     * Indica si el producto ya fue comprado.
     *
     * true  = comprado
     * false = pendiente
    */
    @Column(name = "prod_estado", nullable = false)
    private Boolean estado;
    
    // =====================================================
    // GETTERS Y SETTERS
    // =====================================================
    
    /**
     * Obtiene la lista asociada.
     *
     * @return lista
    */
    public Lista getLista() {
        return lista;
    }

    /**
     * Asigna la lista asociada.
     *
     * @param lista lista
    */
    public void setLista(Lista lista) {
        this.lista = lista;
    }

    /**
     * Obtiene el producto asociado.
     *
     * @return producto
    */
    public Producto getProducto() {
        return producto;
    }

    /**
     * Asigna el producto asociado.
     *
     * @param producto producto
    */
    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    /**
     * Obtiene el precio histórico.
     *
     * @return precio
    */
    public BigDecimal getPrecio() {
        return precio;
    }

    /**
     * Asigna el precio histórico.
     *
     * @param precio precio
    */
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    /**
     * Obtiene la prioridad del producto.
     *
     * @return prioridad
    */
    public String getPrioridad() {
        return prioridad;
    }

    /**
     * Asigna la prioridad del producto.
     *
     * @param prioridad prioridad
    */
    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    /**
     * Obtiene la cantidad del producto.
     *
     * @return cantidad
    */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     * Asigna la cantidad del producto.
     *
     * @param cantidad cantidad
    */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Obtiene el estado del producto.
     *
     * @return estado
    */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * Asigna el estado del producto.
     *
     * @param estado estado
    */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
    
}
