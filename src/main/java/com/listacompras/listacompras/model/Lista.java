/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

/**
 * =========================================================
 * ENTIDAD LISTA
 * =========================================================
 *
 * Esta clase representa la tabla "lista" en la base de datos.
 *
 * Contiene la información relacionada con las listas de compras:
 * - Usuario propietario
 * - Nombre de la lista
 * - Descripción
 * - Estado
 * - Fecha
 * - Total acumulado
 *
 * @author fer_g
*/
@Entity
@Table(name = "lista")
public class Lista {
    
    /**
     * =====================================================
     * ID DE LA LISTA
     * =====================================================
     *
     * Clave primaria generada automáticamente.
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "list_id")
    private Integer id;
    
    /**
     * =====================================================
     * RELACIÓN CON USUARIO
     * =====================================================
     *
     * Un usuario puede o no crear muchas tablas
     * Muchas listas pueden pertenecer a un solo usuario.
    */
    @ManyToOne
    @JoinColumn(name = "usu_id", nullable = false)
    private Usuario usuario;
    
    /**
     * =====================================================
     * NOMBRE DE LA LISTA
     * =====================================================
    */
    @Column(name = "list_nombre", nullable = false, length = 50)
    private String nombre;
    
    /**
     * =====================================================
     * DESCRIPCIÓN DE LA LISTA
     * =====================================================
    */
    @Column(name = "list_descripcion", length = 200)
    private String descripcion;
    
    /**
     * =====================================================
     * ESTADO DE LA LISTA
     * =====================================================
     *
     * true  = activa
     * false = finalizada/inactiva
    */
    @Column(name = "list_estado")
    private Boolean estado;
    
    /**
     * =====================================================
     * FECHA DE CREACIÓN O REGISTRO
     * =====================================================
    */
    @Column(name = "list_fecha", nullable = false)
    private LocalDate fecha;
    
    /**
     * =====================================================
     * TOTAL DE LA LISTA
     * =====================================================
     *
     * Representa el costo total acumulado de los productos.
    */
    @Column(name = "list_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal total;
    
    /* =====================================================
       GETTERS Y SETTERS
       =====================================================
    */
    
    /**
     * Obtiene el ID de la lista.
     *
     * @return ID de la lista
    */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el ID de la lista.
     *
     * @param id ID de la lista
    */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el usuario propietario de la lista.
     *
     * @return usuario propietario
    */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Establece el usuario propietario de la lista.
     *
     * @param usuario usuario propietario
    */
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * Obtiene el nombre de la lista.
     *
     * @return nombre de la lista
    */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la lista.
     *
     * @param nombre nombre de la lista
    */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción de la lista.
     *
     * @return descripción de la lista
    */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción de la lista.
     *
     * @param descripcion descripción de la lista
    */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el estado de la lista.
     *
     * @return estado de la lista
    */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * Establece el estado de la lista.
     *
     * @param estado estado de la lista
    */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * Obtiene la fecha de la lista.
     *
     * @return fecha de la lista
    */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha de la lista.
     *
     * @param fecha fecha de la lista
    */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene el total acumulado de la lista.
     *
     * @return total de la lista
    */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Establece el total acumulado de la lista.
     *
     * @param total total de la lista
    */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    
}
