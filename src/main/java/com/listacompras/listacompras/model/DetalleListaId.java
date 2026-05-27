/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author fer_g
 */
public class DetalleListaId implements Serializable {
    private Integer lista;
    
    private Integer producto;

    public DetalleListaId() {
        
    }

    public DetalleListaId(Integer lista, Integer producto) {
        this.lista = lista;
        this.producto = producto;
    }
    
    @Override
    public boolean equals(Object o) {
        if(this == o) {
            return true;
        }
        
        if(o == null || getClass() != o.getClass()) {
            return false;
        }
        
        DetalleListaId that = (DetalleListaId) o;
        
        return Objects.equals(lista, that.lista) && Objects.equals(producto, that.producto);
    }
    
    //HASHCODE
    @Override
    public int hashCode() {
        return Objects.hash(lista, producto);
    }
    
    //GETTERS Y SETTERS

    public Integer getLista() {
        return lista;
    }

    public void setLista(Integer lista) {
        this.lista = lista;
    }

    public Integer getProducto() {
        return producto;
    }

    public void setProducto(Integer producto) {
        this.producto = producto;
    }
    
}
