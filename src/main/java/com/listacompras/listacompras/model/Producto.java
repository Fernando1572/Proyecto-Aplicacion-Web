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
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prod_id")
    private Integer id;
    
    //CATEGORIA
    @ManyToOne
    @JoinColumn(name = "cat_id", nullable = false)
    private Categoria categoria;
    
    @Column(name = "prod_nombre", nullable = false, length = 50)
    private String nombre;
    
    @Column(name = "prod_descripcion", length = 50)
    private String descripcion;
    
    @Column(name = "prod_imagen", length = 250)
    private String imagen;
    
    @Column(name = "prod_precio", precision = 10, scale = 2)
    private BigDecimal precio;
    
    //GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    
}
