/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
/**
 *
 * @author fer_g
 */
@Entity
@Table(name = "lista")
public class Lista {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "list_id")
    private Integer id;
    
    // Relación con la tabla usuario
    @ManyToOne
    @JoinColumn(name = "usu_id", nullable = false)
    private Usuario usuario;
    
    @Column(name = "list_nombre", nullable = false, length = 50)
    private String nombre;
    
    @Column(name = "list_descripcion", length = 200)
    private String descripcion;
    
    @Column(name = "list_estado")
    private Boolean estado;
    
    @Column(name = "list_fecha", nullable = false)
    private LocalDate fecha;
    
    @Column(name = "list_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal total;
    
    // GETTERS Y SETTERS
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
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

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    
}
