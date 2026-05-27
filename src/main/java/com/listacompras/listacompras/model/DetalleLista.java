/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.math.BigDecimal;

import jakarta.persistence.*;
/**
 *
 * @author fer_g
 */
@Entity
@IdClass(DetalleListaId.class)
@Table(name = "detalle_lista")
public class DetalleLista {
    //LISTA
    @Id
    @ManyToOne
    @JoinColumn(name = "list_id")
    private Lista lista;
    
    //PRODUCTO
    @Id
    @ManyToOne
    @JoinColumn(name = "prod_id")
    private Producto producto;
    
    //PRECIO HISTORICO
    @Column(name = "prod_precio", precision = 10, scale = 2)
    private BigDecimal precio;
    
    //PRIORIDAD
    @Column(name = "prod_prioridad", nullable = false, length = 8)
    private String prioridad;
    
    //CANTIDAD
    @Column(name = "prod_cantidad", nullable = false)
    private Integer cantidad;
    
    //ESTADO
    @Column(name = "prod_estado", nullable = false)
    private Boolean estado;
    
    //GEETERS Y SETTERS
    public Lista getLista() {
        return lista;
    }

    public void setLista(Lista lista) {
        this.lista = lista;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
    
}
